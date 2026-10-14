package com.acme.finance.spendctl.receipt.baseline;

import java.util.List;

/** A rule a legacy receipt reservation must pass. Check returns its problems, or none. */
public interface LegacyReceiptReservationRule {
    List<String> check(LegacyReceiptReservation item);
}
