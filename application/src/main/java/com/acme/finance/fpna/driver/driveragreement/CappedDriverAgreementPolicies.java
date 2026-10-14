package com.acme.finance.fpna.driver.driveragreement;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class CappedDriverAgreementPolicies {
    private CappedDriverAgreementPolicies() {}

    /** Puts a capped driver agreement code in its canonical CDA- form. */
    public static String normalizeCappedDriverAgreementCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("CDA-")) {
            return clean;
        }
        return String.format("CDA-%s", clean.replace(" ", "-"));
    }

    public static String cappedDriverAgreementBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }

    public static double cappedDriverAgreementWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 1.33;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
