package com.acme.finance.cashmgmt.pool.budget;

import java.util.List;

/** A rule a tiered pool agreement must pass. Check returns its problems, or none. */
public interface TieredPoolAgreementRule {
    List<String> check(TieredPoolAgreement item);
}
