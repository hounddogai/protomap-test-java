package com.acme.finance.closeops.periodclose.score;

import java.util.List;

/** A rule a adaptive period close score must pass. Check returns its problems, or none. */
public interface AdaptivePeriodCloseScoreRule {
    List<String> check(AdaptivePeriodCloseScore item);
}
