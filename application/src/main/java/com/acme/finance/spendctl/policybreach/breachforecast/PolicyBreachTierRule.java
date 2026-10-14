package com.acme.finance.spendctl.policybreach.breachforecast;

import java.util.List;

/** A rule a policy breach tier must pass. Check returns its problems, or none. */
public interface PolicyBreachTierRule {
    List<String> check(PolicyBreachTier item);
}
