package com.acme.finance.investor.fund.fundmetric;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class FallbackFundGroupPolicies {
    private FallbackFundGroupPolicies() {}

    public static List<String> mergeFallbackFundGroupLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    public static String fallbackFundGroupBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }

    /** Puts a fallback fund group code in its canonical FFG- form. */
    public static String normalizeFallbackFundGroupCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("FFG-")) {
            return clean;
        }
        return String.format("FFG-%s", clean.replace(" ", "-"));
    }
}
