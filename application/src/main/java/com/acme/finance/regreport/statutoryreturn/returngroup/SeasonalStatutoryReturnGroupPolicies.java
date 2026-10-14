package com.acme.finance.regreport.statutoryreturn.returngroup;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class SeasonalStatutoryReturnGroupPolicies {
    private SeasonalStatutoryReturnGroupPolicies() {}

    /** Puts a seasonal statutory return group code in its canonical SSRG- form. */
    public static String normalizeSeasonalStatutoryReturnGroupCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SSRG-")) {
            return clean;
        }
        return String.format("SSRG-%s", clean.replace(" ", "-"));
    }

    public static String seasonalStatutoryReturnGroupBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }
}
