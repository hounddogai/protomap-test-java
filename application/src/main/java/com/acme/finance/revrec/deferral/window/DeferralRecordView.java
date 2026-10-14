package com.acme.finance.revrec.deferral.window;

/** How screens and exports show a deferral record. */
public record DeferralRecordView(
        String codeText,
        String label,
        String rate,
        String counterparty,
        String channel,
        String pinned,
        String weight,
        String statusLabel) {}
