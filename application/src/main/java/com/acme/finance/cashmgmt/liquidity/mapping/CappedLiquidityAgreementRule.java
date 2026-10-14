package com.acme.finance.cashmgmt.liquidity.mapping;

import java.util.List;

/** A rule a capped liquidity agreement must pass. Check returns its problems, or none. */
public interface CappedLiquidityAgreementRule {
    List<String> check(CappedLiquidityAgreement item);
}
