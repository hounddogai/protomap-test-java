package com.acme.finance.closeops.consolidation.review;

import java.util.List;

/** A rule a tiered consolidation exception must pass. Check returns its problems, or none. */
public interface TieredConsolidationExceptionRule {
    List<String> check(TieredConsolidationException item);
}
