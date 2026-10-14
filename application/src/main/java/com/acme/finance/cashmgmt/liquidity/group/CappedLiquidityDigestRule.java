package com.acme.finance.cashmgmt.liquidity.group;

import java.util.List;

/** A rule a capped liquidity digest must pass. Check returns its problems, or none. */
public interface CappedLiquidityDigestRule {
    List<String> check(CappedLiquidityDigest item);
}
