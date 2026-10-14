package com.acme.finance.spendctl.receipt.score;

import java.util.List;

/** A rule a receipt reservation must pass. Check returns its problems, or none. */
public interface ReceiptReservationRule {
    List<String> check(ReceiptReservation item);
}
