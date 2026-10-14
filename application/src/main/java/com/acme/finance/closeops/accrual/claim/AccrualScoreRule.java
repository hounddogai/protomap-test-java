package com.acme.finance.closeops.accrual.claim;

import java.util.List;

/** A rule a accrual score must pass. Check returns its problems, or none. */
public interface AccrualScoreRule {
    List<String> check(AccrualScore item);
}
