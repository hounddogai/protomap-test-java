package com.acme.finance.closeops.elimination.preference;

import java.util.List;

/** A rule a fallback elimination batch must pass. Check returns its problems, or none. */
public interface FallbackEliminationBatchRule {
    List<String> check(FallbackEliminationBatch item);
}
