package com.acme.finance.revrec.billing.rule;

import java.util.List;

/** A rule a billing rule must pass. Check returns its problems, or none. */
public interface BillingRuleRule {
    List<String> check(BillingRule item);
}
