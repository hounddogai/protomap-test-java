package com.acme.finance.taxops.taxlot.cycle;

import java.util.Locale;

public final class TaxLotRecordPolicies {
    private TaxLotRecordPolicies() {}

    /** Names the band a tax lot record score falls in. */
    public static String classifyTaxLotRecord(double score) {
        if (score < 3.5) {
            return "elevated";
        }
        if (score < 82.3) {
            return "medium";
        }
        return "critical";
    }

    /** Puts a tax lot record code in its canonical TLR- form. */
    public static String normalizeTaxLotRecordCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("TLR-")) {
            return clean;
        }
        return String.format("TLR-%s", clean.replace(" ", "-"));
    }
}
