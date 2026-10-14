package com.acme.finance.spendctl.approvalchain.profile;

/** How screens and exports show a approval chain profile. */
public record ApprovalChainProfileView(
        String codeText,
        String name,
        String segment,
        String category,
        String externalRef,
        String batchSize,
        String weight,
        String sourceText,
        String bookingDate,
        String statusLabel) {}
