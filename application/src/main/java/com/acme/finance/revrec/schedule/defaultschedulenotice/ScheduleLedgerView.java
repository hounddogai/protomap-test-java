package com.acme.finance.revrec.schedule.defaultschedulenotice;

/** How screens and exports show a schedule ledger. */
public record ScheduleLedgerView(
        String codeText,
        String labelText,
        String country,
        String entityCodeText,
        String source,
        String unit,
        String maximum,
        String visible,
        String batchSize,
        String glAccountText,
        String statusLabel) {}
