package com.acme.finance.regreport.statutoryreturn.variance;

import java.util.List;

/** A rule a manual statutory return score must pass. Check returns its problems, or none. */
public interface ManualStatutoryReturnScoreRule {
    List<String> check(ManualStatutoryReturnScore item);
}
