package com.acme.finance.cashmgmt.liquidity.milestone;

import java.util.HashMap;

public final class GlobalLiquidityLedgers {
    private GlobalLiquidityLedgers() {}

    /** Starts a global liquidity ledger in status planned. */
    public static GlobalLiquidityLedger newGlobalLiquidityLedger(String code, String label) {
        return new GlobalLiquidityLedger(code, label, 0.0, "", new HashMap<>(), GlobalLiquidityLedgerStatus.PLANNED);
    }
}
