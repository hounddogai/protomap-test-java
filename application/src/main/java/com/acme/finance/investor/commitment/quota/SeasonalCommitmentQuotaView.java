package com.acme.finance.investor.commitment.quota;

/** How screens and exports show a seasonal commitment quota. */
public record SeasonalCommitmentQuotaView(
        String codeText,
        String labelText,
        String priorityText,
        String maximum,
        String ceilingText,
        String entityCodeText,
        String countryText,
        String retries,
        String amount,
        String statusLabel) {}
