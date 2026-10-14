package com.acme.finance.closeops.elimination.estimate;

import java.util.List;

/** A rule a elimination score must pass. Check returns its problems, or none. */
public interface EliminationScoreRule {
    List<String> check(EliminationScore item);
}
