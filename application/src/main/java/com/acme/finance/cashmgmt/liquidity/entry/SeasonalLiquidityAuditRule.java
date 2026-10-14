package com.acme.finance.cashmgmt.liquidity.entry;

import java.util.List;

/** A rule a seasonal liquidity audit must pass. Check returns its problems, or none. */
public interface SeasonalLiquidityAuditRule {
    List<String> check(SeasonalLiquidityAudit item);
}
