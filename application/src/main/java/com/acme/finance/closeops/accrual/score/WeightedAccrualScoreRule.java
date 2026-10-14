package com.acme.finance.closeops.accrual.score;

import java.util.List;

/** A rule a weighted accrual score must pass. Check returns its problems, or none. */
public interface WeightedAccrualScoreRule {
    List<String> check(WeightedAccrualScore item);
}
