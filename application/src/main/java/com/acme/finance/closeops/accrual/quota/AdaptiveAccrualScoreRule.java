package com.acme.finance.closeops.accrual.quota;

import java.util.List;

/** A rule a adaptive accrual score must pass. Check returns its problems, or none. */
public interface AdaptiveAccrualScoreRule {
    List<String> check(AdaptiveAccrualScore item);
}
