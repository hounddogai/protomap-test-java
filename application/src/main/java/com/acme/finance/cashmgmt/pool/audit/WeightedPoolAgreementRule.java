package com.acme.finance.cashmgmt.pool.audit;

import java.util.List;

/** A rule a weighted pool agreement must pass. Check returns its problems, or none. */
public interface WeightedPoolAgreementRule {
    List<String> check(WeightedPoolAgreement item);
}
