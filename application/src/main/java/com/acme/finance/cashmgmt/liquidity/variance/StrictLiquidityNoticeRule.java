package com.acme.finance.cashmgmt.liquidity.variance;

import java.util.List;

/** A rule a strict liquidity notice must pass. Check returns its problems, or none. */
public interface StrictLiquidityNoticeRule {
    List<String> check(StrictLiquidityNotice item);
}
