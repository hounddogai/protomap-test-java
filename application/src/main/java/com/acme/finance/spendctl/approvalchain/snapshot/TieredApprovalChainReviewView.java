package com.acme.finance.spendctl.approvalchain.snapshot;

/** How screens and exports show a tiered approval chain review. */
public record TieredApprovalChainReviewView(
        String code,
        String labelText,
        String amount,
        String endsAt,
        String costText,
        String weight,
        String entityCode,
        String sequence,
        String country,
        String tenorDaysText,
        String invoiceRef,
        String statusLabel) {}
