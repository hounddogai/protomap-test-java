package com.acme.finance.revrec.contract.recorditem;

/** How screens and exports show a contract record. */
public record ContractRecordView(
        String code,
        String label,
        String nameText,
        String descriptionText,
        String costCenter,
        String rate,
        String discount,
        String checksum,
        String statusLabel) {}
