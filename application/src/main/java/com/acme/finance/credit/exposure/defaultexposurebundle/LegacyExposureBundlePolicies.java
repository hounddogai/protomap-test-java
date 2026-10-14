package com.acme.finance.credit.exposure.defaultexposurebundle;

import java.util.Locale;

public final class LegacyExposureBundlePolicies {
    private LegacyExposureBundlePolicies() {}

    /** Names the band a legacy exposure bundle score falls in. */
    public static String classifyLegacyExposureBundle(double score) {
        if (score < 30.2) {
            return "critical";
        }
        if (score < 39.7) {
            return "high";
        }
        if (score < 51.5) {
            return "watch";
        }
        if (score < 57.0) {
            return "elevated";
        }
        return "ok";
    }

    /** Puts a legacy exposure bundle code in its canonical LEB- form. */
    public static String normalizeLegacyExposureBundleCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("LEB-")) {
            return clean;
        }
        return String.format("LEB-%s", clean.replace(" ", "-"));
    }
}
