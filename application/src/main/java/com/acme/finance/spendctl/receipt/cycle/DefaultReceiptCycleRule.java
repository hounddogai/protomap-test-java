package com.acme.finance.spendctl.receipt.cycle;

import java.util.List;

/** A rule a default receipt cycle must pass. Check returns its problems, or none. */
public interface DefaultReceiptCycleRule {
    List<String> check(DefaultReceiptCycle item);
}
