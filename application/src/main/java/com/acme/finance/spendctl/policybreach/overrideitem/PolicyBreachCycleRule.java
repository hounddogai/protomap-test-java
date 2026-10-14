package com.acme.finance.spendctl.policybreach.overrideitem;

import java.util.List;

/** A rule a policy breach cycle must pass. Check returns its problems, or none. */
public interface PolicyBreachCycleRule {
    List<String> check(PolicyBreachCycle item);
}
