package com.acme.finance.revrec.billing.checkpoint;

/** How screens and exports show a billing checkpoint. */
public record BillingCheckpointView(
        String codeText,
        String labelText,
        String entityCode,
        String externalRef,
        String principal,
        String counterparty,
        String amount,
        String durationMinutes,
        String activeText,
        String createdAt,
        String statusLabel) {}
