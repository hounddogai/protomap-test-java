package com.acme.finance.regreport.template.draft;

/** How screens and exports show a batched template reservation. */
public record BatchedTemplateReservationView(
        String code,
        String name,
        String label,
        String discount,
        String exposure,
        String updatedAt,
        String priorityText,
        String approvalLimit,
        String statusLabel) {}
