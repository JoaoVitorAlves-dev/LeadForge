package com.example.leadforge.domain.entity;

import com.example.leadforge.domain.enums.StatusWebhook;
import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "webhook_event")
public class WebhookEvent {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, columnDefinition = "TEXT")
    private String eventId;

    @Column(nullable = false)
    private String eventType;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String payload;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private StatusWebhook status;

    @Column(nullable = false)
    private Integer tentativas;

    @Column(nullable = false)
    private LocalDateTime recebidoEm;

    private LocalDateTime processandoEm;

    private LocalDateTime processadoEm;

    @PrePersist
    public void prePersist() {
        if (tentativas == null) {
            tentativas = 0;
        }

        status = StatusWebhook.RECEBIDO;
        recebidoEm = LocalDateTime.now();
    }

    public WebhookEvent() {
    }

    public WebhookEvent(Long id, String eventId, String eventType, String payload, StatusWebhook status, Integer tentativas, LocalDateTime recebidoEm, LocalDateTime processandoEm, LocalDateTime processadoEm) {
        this.id = id;
        this.eventId = eventId;
        this.eventType = eventType;
        this.payload = payload;
        this.status = status;
        this.tentativas = tentativas;
        this.recebidoEm = recebidoEm;
        this.processandoEm = processandoEm;
        this.processadoEm = processadoEm;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getEventId() {
        return eventId;
    }

    public void setEventId(String eventId) {
        this.eventId = eventId;
    }

    public String getEventType() {
        return eventType;
    }

    public void setEventType(String eventType) {
        this.eventType = eventType;
    }

    public String getPayload() {
        return payload;
    }

    public void setPayload(String payload) {
        this.payload = payload;
    }

    public StatusWebhook getStatus() {
        return status;
    }

    public void setStatus(StatusWebhook status) {
        this.status = status;
    }

    public Integer getTentativas() {
        return tentativas;
    }

    public void setTentativas(Integer tentativas) {
        this.tentativas = tentativas;
    }

    public LocalDateTime getRecebidoEm() {
        return recebidoEm;
    }

    public void setRecebidoEm(LocalDateTime recebidoEm) {
        this.recebidoEm = recebidoEm;
    }

    public LocalDateTime getProcessandoEm() {
        return processandoEm;
    }

    public void setProcessandoEm(LocalDateTime processandoEm) {
        this.processandoEm = processandoEm;
    }

    public LocalDateTime getProcessadoEm() {
        return processadoEm;
    }

    public void setProcessadoEm(LocalDateTime processadoEm) {
        this.processadoEm = processadoEm;
    }
}
