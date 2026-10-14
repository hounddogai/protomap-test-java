package com.acme.finance.spendctl.receipt.bundle;

import java.util.List;

/** A rule a receipt metric must pass. Check returns its problems, or none. */
public interface ReceiptMetricRule {
    List<String> check(ReceiptMetric item);
}
