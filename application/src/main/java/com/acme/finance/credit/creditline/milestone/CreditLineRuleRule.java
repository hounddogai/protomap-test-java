package com.acme.finance.credit.creditline.milestone;

import java.util.List;

/** A rule a credit line rule must pass. Check returns its problems, or none. */
public interface CreditLineRuleRule {
    List<String> check(CreditLineRule item);
}
