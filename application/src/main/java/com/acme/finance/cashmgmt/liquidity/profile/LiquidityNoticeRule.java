package com.acme.finance.cashmgmt.liquidity.profile;

import java.util.List;

/** A rule a liquidity notice must pass. Check returns its problems, or none. */
public interface LiquidityNoticeRule {
    List<String> check(LiquidityNotice item);
}
