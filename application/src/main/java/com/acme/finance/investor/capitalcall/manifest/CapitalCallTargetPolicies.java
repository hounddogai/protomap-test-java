package com.acme.finance.investor.capitalcall.manifest;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CapitalCallTargetPolicies {
    private CapitalCallTargetPolicies() {}

    public static List<String> mergeCapitalCallTargetLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    public static String capitalCallTargetBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }

    /** Names the band a capital call target score falls in. */
    public static String classifyCapitalCallTarget(double score) {
        if (score < 4.4) {
            return "watch";
        }
        if (score < 59.0) {
            return "high";
        }
        return "minimal";
    }

    /** Puts a capital call target code in its canonical CCT- form. */
    public static String normalizeCapitalCallTargetCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("CCT-")) {
            return clean;
        }
        return String.format("CCT-%s", clean.replace(" ", "-"));
    }
}
