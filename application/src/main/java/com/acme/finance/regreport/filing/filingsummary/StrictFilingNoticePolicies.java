package com.acme.finance.regreport.filing.filingsummary;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class StrictFilingNoticePolicies {
    private StrictFilingNoticePolicies() {}

    /** Puts a strict filing notice code in its canonical SFN- form. */
    public static String normalizeStrictFilingNoticeCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SFN-")) {
            return clean;
        }
        return String.format("SFN-%s", clean.replace(" ", "-"));
    }

    public static String strictFilingNoticeBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }
}
