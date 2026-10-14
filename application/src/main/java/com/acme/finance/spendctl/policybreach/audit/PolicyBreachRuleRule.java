package com.acme.finance.spendctl.policybreach.audit;

import java.util.List;

/** A rule a policy breach rule must pass. Check returns its problems, or none. */
public interface PolicyBreachRuleRule {
    List<String> check(PolicyBreachRule item);
}
