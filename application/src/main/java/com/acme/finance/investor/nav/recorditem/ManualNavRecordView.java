package com.acme.finance.investor.nav.recorditem;

/** How screens and exports show a manual nav record. */
public record ManualNavRecordView(
        String codeText,
        String nameText,
        String countryText,
        String sequence,
        String counterparty,
        String statusLabel) {}
