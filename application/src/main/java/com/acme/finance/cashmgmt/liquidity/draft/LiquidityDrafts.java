package com.acme.finance.cashmgmt.liquidity.draft;

public final class LiquidityDrafts {
    private LiquidityDrafts() {}

    /** Starts a liquidity draft in status requested. */
    public static LiquidityDraft newLiquidityDraft(String code, String name) {
        return new LiquidityDraft(code, name, 0.0, "", 0.0, "", LiquidityDraftStatus.REQUESTED);
    }
}
