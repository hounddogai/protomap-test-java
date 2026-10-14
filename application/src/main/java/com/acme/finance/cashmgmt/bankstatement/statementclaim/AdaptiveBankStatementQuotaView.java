package com.acme.finance.cashmgmt.bankstatement.statementclaim;

/** How screens and exports show a adaptive bank statement quota. */
public record AdaptiveBankStatementQuotaView(
        String code,
        String name,
        String budget,
        String unit,
        String category,
        String version,
        String ownerId,
        String ceiling,
        String bookingDate,
        String source,
        String statusLabel) {}
