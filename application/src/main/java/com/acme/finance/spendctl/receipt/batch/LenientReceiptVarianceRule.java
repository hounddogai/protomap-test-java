package com.acme.finance.spendctl.receipt.batch;

import java.util.List;

/** A rule a lenient receipt variance must pass. Check returns its problems, or none. */
public interface LenientReceiptVarianceRule {
    List<String> check(LenientReceiptVariance item);
}
