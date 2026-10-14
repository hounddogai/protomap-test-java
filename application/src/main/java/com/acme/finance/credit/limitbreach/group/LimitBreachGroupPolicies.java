package com.acme.finance.credit.limitbreach.group;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class LimitBreachGroupPolicies {
    private LimitBreachGroupPolicies() {}

    public static String limitBreachGroupBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }

    /** Puts a limit breach group code in its canonical LBG- form. */
    public static String normalizeLimitBreachGroupCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("LBG-")) {
            return clean;
        }
        return String.format("LBG-%s", clean.replace(" ", "-"));
    }
}
