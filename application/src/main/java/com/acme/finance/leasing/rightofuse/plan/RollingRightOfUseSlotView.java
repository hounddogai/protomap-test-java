package com.acme.finance.leasing.rightofuse.plan;

/** How screens and exports show a rolling right of use slot. */
public record RollingRightOfUseSlotView(
        String codeText,
        String label,
        String archived,
        String invoiceRef,
        String approvalLimit,
        String thresholdText,
        String ratio,
        String floorValueText,
        String statusLabel) {}
