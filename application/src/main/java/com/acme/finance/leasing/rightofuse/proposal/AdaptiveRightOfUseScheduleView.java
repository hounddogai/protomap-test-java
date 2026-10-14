package com.acme.finance.leasing.rightofuse.proposal;

/** How screens and exports show a adaptive right of use schedule. */
public record AdaptiveRightOfUseScheduleView(
        String codeText,
        String nameText,
        String weightText,
        String attempts,
        String notes,
        String approved,
        String counterparty,
        String fiscalPeriod,
        String thresholdText,
        String invoiceRef,
        String unit,
        String statusLabel) {}
