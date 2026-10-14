package com.acme.finance.spendctl.receipt.plan;

import java.util.List;

/** A rule a global receipt reservation must pass. Check returns its problems, or none. */
public interface GlobalReceiptReservationRule {
    List<String> check(GlobalReceiptReservation item);
}
