package com.acme.finance.cashmgmt.sweep.policy;

import java.util.List;

/** A rule a primary sweep rule must pass. Check returns its problems, or none. */
public interface PrimarySweepRuleRule {
    List<String> check(PrimarySweepRule item);
}
