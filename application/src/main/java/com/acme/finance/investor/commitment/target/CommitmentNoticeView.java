package com.acme.finance.investor.commitment.target;

/** How screens and exports show a commitment notice. */
public record CommitmentNoticeView(
        String codeText,
        String label,
        String minimum,
        String durationMinutes,
        String valueDateText,
        String counterparty,
        String categoryText,
        String segment,
        String statusLabel) {}
