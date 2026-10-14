package com.acme.finance.cashmgmt.liquidity.tier;

import java.util.List;

/** A rule a pending liquidity agreement must pass. Check returns its problems, or none. */
public interface PendingLiquidityAgreementRule {
    List<String> check(PendingLiquidityAgreement item);
}
