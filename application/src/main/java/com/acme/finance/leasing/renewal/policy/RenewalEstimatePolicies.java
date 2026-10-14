package com.acme.finance.leasing.renewal.policy;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RenewalEstimatePolicies {
    private RenewalEstimatePolicies() {}

    public static String renewalEstimateBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }

    /** Puts a renewal estimate code in its canonical RE- form. */
    public static String normalizeRenewalEstimateCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("RE-")) {
            return clean;
        }
        return String.format("RE-%s", clean.replace(" ", "-"));
    }

    public static List<String> mergeRenewalEstimateLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
