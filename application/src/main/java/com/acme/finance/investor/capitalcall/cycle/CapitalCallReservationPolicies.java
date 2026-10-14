package com.acme.finance.investor.capitalcall.cycle;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CapitalCallReservationPolicies {
    private CapitalCallReservationPolicies() {}

    public static String capitalCallReservationBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }

    /** Puts a capital call reservation code in its canonical CCR- form. */
    public static String normalizeCapitalCallReservationCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("CCR-")) {
            return clean;
        }
        return String.format("CCR-%s", clean.replace(" ", "-"));
    }

    public static List<String> mergeCapitalCallReservationLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
