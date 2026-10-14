package com.acme.finance.spendctl.policybreach.manualbreachwindow;

import java.util.List;

/** A rule a tiered policy breach score must pass. Check returns its problems, or none. */
public interface TieredPolicyBreachScoreRule {
    List<String> check(TieredPolicyBreachScore item);
}
