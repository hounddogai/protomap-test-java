package com.acme.finance.fpna.driver.forecast;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class StrictDriverTierPolicies {
    private StrictDriverTierPolicies() {}

    public static String strictDriverTierBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }

    /** Puts a strict driver tier code in its canonical SDT- form. */
    public static String normalizeStrictDriverTierCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SDT-")) {
            return clean;
        }
        return String.format("SDT-%s", clean.replace(" ", "-"));
    }

    public static List<String> mergeStrictDriverTierLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
