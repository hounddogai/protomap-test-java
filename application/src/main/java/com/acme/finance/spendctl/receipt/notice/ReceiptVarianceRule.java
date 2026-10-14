package com.acme.finance.spendctl.receipt.notice;

import java.util.List;

/** A rule a receipt variance must pass. Check returns its problems, or none. */
public interface ReceiptVarianceRule {
    List<String> check(ReceiptVariance item);
}
