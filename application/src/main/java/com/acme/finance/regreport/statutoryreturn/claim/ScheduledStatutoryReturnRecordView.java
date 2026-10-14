package com.acme.finance.regreport.statutoryreturn.claim;

/** How screens and exports show a scheduled statutory return record. */
public record ScheduledStatutoryReturnRecordView(
        String codeText,
        String title,
        String budgetText,
        String startsAtText,
        String active,
        String statusLabel) {}
