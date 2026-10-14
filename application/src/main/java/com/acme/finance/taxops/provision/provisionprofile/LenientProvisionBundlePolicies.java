package com.acme.finance.taxops.provision.provisionprofile;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class LenientProvisionBundlePolicies {
    private LenientProvisionBundlePolicies() {}

    /** Names the band a lenient provision bundle score falls in. */
    public static String classifyLenientProvisionBundle(double score) {
        if (score < 1.2) {
            return "low";
        }
        if (score < 6.4) {
            return "watch";
        }
        return "elevated";
    }

    /** Puts a lenient provision bundle code in its canonical LPB- form. */
    public static String normalizeLenientProvisionBundleCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("LPB-")) {
            return clean;
        }
        return String.format("LPB-%s", clean.replace(" ", "-"));
    }

    public static String lenientProvisionBundleBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }
}
