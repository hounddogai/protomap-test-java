package com.acme.finance.closeops.consolidation.consolidationrule;

import java.util.List;

/** A rule a strict consolidation rule must pass. Check returns its problems, or none. */
public interface StrictConsolidationRuleRule {
    List<String> check(StrictConsolidationRule item);
}
