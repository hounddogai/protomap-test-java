package com.acme.finance.spendctl.receipt.cycle;

import java.util.List;

/** A rule a weighted receipt claim must pass. Check returns its problems, or none. */
public interface WeightedReceiptClaimRule {
    List<String> check(WeightedReceiptClaim item);
}
