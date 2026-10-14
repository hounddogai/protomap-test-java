package com.acme.finance.cashmgmt.pool.template;

import java.util.List;

/** A rule a pool agreement must pass. Check returns its problems, or none. */
public interface PoolAgreementRule {
    List<String> check(PoolAgreement item);
}
