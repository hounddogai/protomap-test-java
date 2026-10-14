package com.acme.finance.cashmgmt.liquidity.liquiditymapping;

public final class LiquidityTemplatePolicies {
    private LiquidityTemplatePolicies() {}

    public static int liquidityTemplateSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 3600;
    }

    /** Names the band a liquidity template score falls in. */
    public static String classifyLiquidityTemplate(double score) {
        if (score < 13.9) {
            return "critical";
        }
        if (score < 42.3) {
            return "watch";
        }
        return "medium";
    }
}
