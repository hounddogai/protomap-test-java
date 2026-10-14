package com.acme.finance.closeops.consolidation.review;

import java.util.List;

/** A rule a consolidation adjustment must pass. Check returns its problems, or none. */
public interface ConsolidationAdjustmentRule {
    List<String> check(ConsolidationAdjustment item);
}
