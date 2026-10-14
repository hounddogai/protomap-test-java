package com.acme.finance.spendctl.policybreach.draft;

import java.util.List;

/** A rule a scheduled policy breach rule must pass. Check returns its problems, or none. */
public interface ScheduledPolicyBreachRuleRule {
    List<String> check(ScheduledPolicyBreachRule item);
}
