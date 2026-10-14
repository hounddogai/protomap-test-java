package com.acme.finance.investor.fund.assignment;

/** How screens and exports show a fund assignment. */
public record FundAssignmentView(
        String codeText,
        String label,
        String archivedText,
        String weight,
        String active,
        String statusLabel) {}
