package com.acme.finance.closeops.elimination.variance;

import java.util.List;

/** A rule a global elimination score must pass. Check returns its problems, or none. */
public interface GlobalEliminationScoreRule {
    List<String> check(GlobalEliminationScore item);
}
