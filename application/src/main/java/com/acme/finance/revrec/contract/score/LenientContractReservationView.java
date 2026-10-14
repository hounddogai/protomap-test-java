package com.acme.finance.revrec.contract.score;

/** How screens and exports show a lenient contract reservation. */
public record LenientContractReservationView(
        String code,
        String name,
        String endsAtText,
        String floorValue,
        String ceiling,
        String capacity,
        String locale,
        String tenorDaysText,
        String statusLabel) {}
