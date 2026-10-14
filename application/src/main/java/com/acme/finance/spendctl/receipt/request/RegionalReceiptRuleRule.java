package com.acme.finance.spendctl.receipt.request;

import java.util.List;

/** A rule a regional receipt rule must pass. Check returns its problems, or none. */
public interface RegionalReceiptRuleRule {
    List<String> check(RegionalReceiptRule item);
}
