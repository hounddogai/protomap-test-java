package com.acme.finance.spendctl.receipt.quota;

import java.util.List;

/** A rule a rolling receipt reservation must pass. Check returns its problems, or none. */
public interface RollingReceiptReservationRule {
    List<String> check(RollingReceiptReservation item);
}
