package com.acme.finance.spendctl.receipt.rule;

import java.util.List;

/** A rule a receipt rule must pass. Check returns its problems, or none. */
public interface ReceiptRuleRule {
    List<String> check(ReceiptRule item);
}
