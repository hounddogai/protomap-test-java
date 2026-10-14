package com.acme.finance.spendctl.approvalchain.chainoverride;

/** How screens and exports show a lenient approval chain slot. */
public record LenientApprovalChainSlotView(
        String code,
        String labelText,
        String weightText,
        String approved,
        String windowDays,
        String costCenter,
        String countryText,
        String statusLabel) {}
