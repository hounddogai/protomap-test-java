package com.acme.finance.credit.covenant.notice;

import java.util.List;

/** A rule a covenant batch must pass. Check returns its problems, or none. */
public interface CovenantBatchRule {
    List<String> check(CovenantBatch item);
}
