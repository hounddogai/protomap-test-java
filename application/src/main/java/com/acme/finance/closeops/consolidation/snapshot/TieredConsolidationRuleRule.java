package com.acme.finance.closeops.consolidation.snapshot;

import java.util.List;

/** A rule a tiered consolidation rule must pass. Check returns its problems, or none. */
public interface TieredConsolidationRuleRule {
    List<String> check(TieredConsolidationRule item);
}
