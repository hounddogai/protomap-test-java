package com.acme.finance.cashmgmt.liquidity.mapping;

import java.util.List;

/** A rule a liquidity agreement must pass. Check returns its problems, or none. */
public interface LiquidityAgreementRule {
    List<String> check(LiquidityAgreement item);
}
