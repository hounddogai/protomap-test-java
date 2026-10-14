package com.acme.finance.taxops.taxreturn.returngroup;

/** How screens and exports show a capped tax return slot. */
public record CappedTaxReturnSlotView(
        String code,
        String nameText,
        String windowDaysText,
        String ledgerCode,
        String rate,
        String maximumText,
        String bookingDateText,
        String weight,
        String amount,
        String statusLabel) {}
