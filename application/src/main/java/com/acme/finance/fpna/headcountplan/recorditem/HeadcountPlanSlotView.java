package com.acme.finance.fpna.headcountplan.recorditem;

/** How screens and exports show a headcount plan slot. */
public record HeadcountPlanSlotView(
        String code,
        String title,
        String costCenterText,
        String pinnedText,
        String ratioText,
        String minimum,
        String visible,
        String ownerId,
        String bookingDateText,
        String segment,
        String statusLabel) {}
