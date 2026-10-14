package com.acme.finance.spendctl.receipt.request;

import java.util.List;

/** A rule a adaptive receipt request must pass. Check returns its problems, or none. */
public interface AdaptiveReceiptRequestRule {
    List<String> check(AdaptiveReceiptRequest item);
}
