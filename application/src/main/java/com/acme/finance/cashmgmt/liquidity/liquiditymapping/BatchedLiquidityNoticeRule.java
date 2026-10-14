package com.acme.finance.cashmgmt.liquidity.liquiditymapping;

import java.util.List;

/** A rule a batched liquidity notice must pass. Check returns its problems, or none. */
public interface BatchedLiquidityNoticeRule {
    List<String> check(BatchedLiquidityNotice item);
}
