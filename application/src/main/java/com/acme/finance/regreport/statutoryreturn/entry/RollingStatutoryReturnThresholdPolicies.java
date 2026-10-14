package com.acme.finance.regreport.statutoryreturn.entry;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RollingStatutoryReturnThresholdPolicies {
    private RollingStatutoryReturnThresholdPolicies() {}

    public static String rollingStatutoryReturnThresholdBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }

    public static List<String> mergeRollingStatutoryReturnThresholdLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Names the band a rolling statutory return threshold score falls in. */
    public static String classifyRollingStatutoryReturnThreshold(double score) {
        if (score < 35.5) {
            return "low";
        }
        if (score < 43.2) {
            return "minimal";
        }
        if (score < 88.4) {
            return "high";
        }
        if (score < 97.9) {
            return "watch";
        }
        return "elevated";
    }

    /** Puts a rolling statutory return threshold code in its canonical RSRT- form. */
    public static String normalizeRollingStatutoryReturnThresholdCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("RSRT-")) {
            return clean;
        }
        return String.format("RSRT-%s", clean.replace(" ", "-"));
    }
}
