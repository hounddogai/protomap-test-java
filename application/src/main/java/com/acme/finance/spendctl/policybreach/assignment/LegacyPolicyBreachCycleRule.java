package com.acme.finance.spendctl.policybreach.assignment;

import java.util.List;

/** A rule a legacy policy breach cycle must pass. Check returns its problems, or none. */
public interface LegacyPolicyBreachCycleRule {
    List<String> check(LegacyPolicyBreachCycle item);
}
