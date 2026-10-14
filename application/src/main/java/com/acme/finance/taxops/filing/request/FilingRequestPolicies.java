package com.acme.finance.taxops.filing.request;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class FilingRequestPolicies {
    private FilingRequestPolicies() {}

    /** Names the band a filing request score falls in. */
    public static String classifyFilingRequest(double score) {
        if (score < 4.9) {
            return "minimal";
        }
        if (score < 17.2) {
            return "ok";
        }
        if (score < 21.0) {
            return "watch";
        }
        return "medium";
    }

    public static List<String> mergeFilingRequestLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Puts a filing request code in its canonical FR- form. */
    public static String normalizeFilingRequestCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("FR-")) {
            return clean;
        }
        return String.format("FR-%s", clean.replace(" ", "-"));
    }

    public static double filingRequestWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 0.43;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
