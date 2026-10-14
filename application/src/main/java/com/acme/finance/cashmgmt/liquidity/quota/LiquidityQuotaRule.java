package com.acme.finance.cashmgmt.liquidity.quota;

import java.util.List;

/** A rule a liquidity quota must pass. Check returns its problems, or none. */
public interface LiquidityQuotaRule {
    List<String> check(LiquidityQuota item);
}
