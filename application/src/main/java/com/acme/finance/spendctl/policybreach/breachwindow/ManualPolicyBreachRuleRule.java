package com.acme.finance.spendctl.policybreach.breachwindow;

import java.util.List;

/** A rule a manual policy breach rule must pass. Check returns its problems, or none. */
public interface ManualPolicyBreachRuleRule {
    List<String> check(ManualPolicyBreachRule item);
}
