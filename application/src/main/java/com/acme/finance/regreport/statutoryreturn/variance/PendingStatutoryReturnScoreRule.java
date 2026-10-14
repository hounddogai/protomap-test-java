package com.acme.finance.regreport.statutoryreturn.variance;

import java.util.List;

/** A rule a pending statutory return score must pass. Check returns its problems, or none. */
public interface PendingStatutoryReturnScoreRule {
    List<String> check(PendingStatutoryReturnScore item);
}
