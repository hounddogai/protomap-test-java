package com.acme.finance.closeops.elimination.rule;

import java.util.List;

/** A rule a seasonal elimination rule must pass. Check returns its problems, or none. */
public interface SeasonalEliminationRuleRule {
    List<String> check(SeasonalEliminationRule item);
}
