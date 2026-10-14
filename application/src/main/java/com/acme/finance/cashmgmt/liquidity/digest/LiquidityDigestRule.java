package com.acme.finance.cashmgmt.liquidity.digest;

import java.util.List;

/** A rule a liquidity digest must pass. Check returns its problems, or none. */
public interface LiquidityDigestRule {
    List<String> check(LiquidityDigest item);
}
