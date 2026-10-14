package com.acme.finance.revrec.deferral.audit;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class DeferralAuditPolicies {
    private DeferralAuditPolicies() {}

    public static double deferralAuditWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 1.95;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Puts a deferral audit code in its canonical DA- form. */
    public static String normalizeDeferralAuditCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("DA-")) {
            return clean;
        }
        return String.format("DA-%s", clean.replace(" ", "-"));
    }
}
