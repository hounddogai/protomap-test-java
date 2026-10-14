package com.acme.finance.cashmgmt.liquidity.digest;

import java.util.List;

/** A rule a liquidity ledger must pass. Check returns its problems, or none. */
public interface LiquidityLedgerRule {
    List<String> check(LiquidityLedger item);
}
