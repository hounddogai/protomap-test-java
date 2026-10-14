package com.acme.finance.cashmgmt.liquidity.quota;

import java.util.List;

/** A rule a liquidity snapshot must pass. Check returns its problems, or none. */
public interface LiquiditySnapshotRule {
    List<String> check(LiquiditySnapshot item);
}
