package com.acme.finance.closeops.consolidation.plan;

import java.util.List;

/** A rule a consolidation window must pass. Check returns its problems, or none. */
public interface ConsolidationWindowRule {
    List<String> check(ConsolidationWindow item);
}
