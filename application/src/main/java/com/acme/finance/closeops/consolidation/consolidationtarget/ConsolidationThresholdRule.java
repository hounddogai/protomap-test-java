package com.acme.finance.closeops.consolidation.consolidationtarget;

import java.util.List;

/** A rule a consolidation threshold must pass. Check returns its problems, or none. */
public interface ConsolidationThresholdRule {
    List<String> check(ConsolidationThreshold item);
}
