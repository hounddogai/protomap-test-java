package com.acme.finance.spendctl.receipt.review;

import java.util.List;

/** A rule a weighted receipt rule must pass. Check returns its problems, or none. */
public interface WeightedReceiptRuleRule {
    List<String> check(WeightedReceiptRule item);
}
