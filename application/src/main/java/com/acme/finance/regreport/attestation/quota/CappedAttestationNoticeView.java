package com.acme.finance.regreport.attestation.quota;

/** How screens and exports show a capped attestation notice. */
public record CappedAttestationNoticeView(
        String code,
        String name,
        String counterparty,
        String checksumText,
        String graceDaysText,
        String amount,
        String endsAt,
        String unitText,
        String phoneText,
        String fiscalPeriod,
        String reviewer,
        String statusLabel) {}
