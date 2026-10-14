package com.acme.finance.spendctl.receipt.notice;

import java.util.List;

/** A rule a primary receipt rule must pass. Check returns its problems, or none. */
public interface PrimaryReceiptRuleRule {
    List<String> check(PrimaryReceiptRule item);
}
