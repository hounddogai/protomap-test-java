package com.acme.finance.taxops.provision.recorditem;

/** How screens and exports show a provision record. */
public record ProvisionRecordView(
        String code,
        String name,
        String discount,
        String ceiling,
        String retries,
        String statusLabel) {}
