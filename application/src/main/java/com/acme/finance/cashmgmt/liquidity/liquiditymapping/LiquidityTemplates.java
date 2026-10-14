package com.acme.finance.cashmgmt.liquidity.liquiditymapping;

import java.util.ArrayList;

public final class LiquidityTemplates {
    private LiquidityTemplates() {}

    /** Starts a liquidity template in status planned. */
    public static LiquidityTemplate newLiquidityTemplate(String code, String title) {
        return new LiquidityTemplate(code, title, 0, new ArrayList<>(), 0, 0, LiquidityTemplateStatus.PLANNED);
    }
}
