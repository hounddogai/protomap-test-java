package com.acme.finance.spendctl.policybreach.breachforecast;

import java.util.List;

/** A rule a policy breach profile must pass. Check returns its problems, or none. */
public interface PolicyBreachProfileRule {
    List<String> check(PolicyBreachProfile item);
}
