package com.acme.finance.closeops.consolidation.rule;

import java.util.List;

/** A rule a consolidation score must pass. Check returns its problems, or none. */
public interface ConsolidationScoreRule {
    List<String> check(ConsolidationScore item);
}
