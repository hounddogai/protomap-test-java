package com.acme.finance.spendctl.receipt.receiptagreement;

import java.util.List;

/** A rule a receipt estimate must pass. Check returns its problems, or none. */
public interface ReceiptEstimateRule {
    List<String> check(ReceiptEstimate item);
}
