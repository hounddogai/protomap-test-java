package com.acme.finance.spendctl.vendorspend.exception;

import java.util.Locale;

public final class LegacyVendorSpendRecordPolicies {
    private LegacyVendorSpendRecordPolicies() {}

    /** Names the band a legacy vendor spend record score falls in. */
    public static String classifyLegacyVendorSpendRecord(double score) {
        if (score < 24.3) {
            return "ok";
        }
        if (score < 40.6) {
            return "high";
        }
        if (score < 52.4) {
            return "elevated";
        }
        if (score < 58.1) {
            return "minimal";
        }
        return "low";
    }

    /** Puts a legacy vendor spend record code in its canonical LVSR- form. */
    public static String normalizeLegacyVendorSpendRecordCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("LVSR-")) {
            return clean;
        }
        return String.format("LVSR-%s", clean.replace(" ", "-"));
    }
}
