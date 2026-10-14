package com.acme.finance.cashmgmt.cashposition.rule;

import java.util.Locale;

public final class CashPositionAgreementPolicies {
    private CashPositionAgreementPolicies() {}

    /** Puts a cash position agreement code in its canonical CPA- form. */
    public static String normalizeCashPositionAgreementCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("CPA-")) {
            return clean;
        }
        return String.format("CPA-%s", clean.replace(" ", "-"));
    }

    /** Names the band a cash position agreement score falls in. */
    public static String classifyCashPositionAgreement(double score) {
        if (score < 57.1) {
            return "elevated";
        }
        if (score < 70.6) {
            return "ok";
        }
        return "high";
    }
}
