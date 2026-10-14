package com.acme.finance.spendctl.receipt.draft;

import java.util.List;

/** A rule a receipt cycle must pass. Check returns its problems, or none. */
public interface ReceiptCycleRule {
    List<String> check(ReceiptCycle item);
}
