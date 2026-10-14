package com.acme.finance.spendctl.receipt.review;

import java.util.List;

/** A rule a adaptive receipt claim must pass. Check returns its problems, or none. */
public interface AdaptiveReceiptClaimRule {
    List<String> check(AdaptiveReceiptClaim item);
}
