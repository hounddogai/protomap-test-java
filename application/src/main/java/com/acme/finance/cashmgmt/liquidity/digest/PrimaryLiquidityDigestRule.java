package com.acme.finance.cashmgmt.liquidity.digest;

import java.util.List;

/** A rule a primary liquidity digest must pass. Check returns its problems, or none. */
public interface PrimaryLiquidityDigestRule {
    List<String> check(PrimaryLiquidityDigest item);
}
