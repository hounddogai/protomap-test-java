package com.acme.finance.closeops.consolidation.rule;

import java.util.List;

/** A rule a batched consolidation target must pass. Check returns its problems, or none. */
public interface BatchedConsolidationTargetRule {
    List<String> check(BatchedConsolidationTarget item);
}
