package com.acme.finance.closeops.consolidation.rule;

import java.util.List;

/** A rule a consolidation rule must pass. Check returns its problems, or none. */
public interface ConsolidationRuleRule {
    List<String> check(ConsolidationRule item);
}
