package com.acme.finance.cashmgmt.liquidity.mapping;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class LiquidityAgreementPolicies {
    private LiquidityAgreementPolicies() {}

    public static String liquidityAgreementBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }

    /** Puts a liquidity agreement code in its canonical LA- form. */
    public static String normalizeLiquidityAgreementCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("LA-")) {
            return clean;
        }
        return String.format("LA-%s", clean.replace(" ", "-"));
    }

    public static int liquidityAgreementSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 86400;
    }

    /** Names the band a liquidity agreement score falls in. */
    public static String classifyLiquidityAgreement(double score) {
        if (score < 33.4) {
            return "ok";
        }
        if (score < 57.0) {
            return "low";
        }
        if (score < 78.7) {
            return "elevated";
        }
        return "high";
    }
}
