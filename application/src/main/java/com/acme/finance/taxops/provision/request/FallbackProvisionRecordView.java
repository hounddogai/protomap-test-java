package com.acme.finance.taxops.provision.request;

/** How screens and exports show a fallback provision record. */
public record FallbackProvisionRecordView(
        String code,
        String labelText,
        String amount,
        String quantity,
        String source,
        String limitText,
        String regionText,
        String activeText,
        String approved,
        String entityCode,
        String statusLabel) {}
