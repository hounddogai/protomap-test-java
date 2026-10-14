package com.acme.finance.spendctl.approvalchain.chainprofile;

/** How screens and exports show a default approval chain profile. */
public record DefaultApprovalChainProfileView(
        String code,
        String labelText,
        String country,
        String timezone,
        String costText,
        String graceDaysText,
        String ledgerCodeText,
        String invoiceRef,
        String expiresAtText,
        String limit,
        String startsAtText,
        String statusLabel) {}
