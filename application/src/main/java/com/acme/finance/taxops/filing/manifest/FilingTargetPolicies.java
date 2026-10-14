package com.acme.finance.taxops.filing.manifest;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class FilingTargetPolicies {
    private FilingTargetPolicies() {}

    /** Puts a filing target code in its canonical FT- form. */
    public static String normalizeFilingTargetCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("FT-")) {
            return clean;
        }
        return String.format("FT-%s", clean.replace(" ", "-"));
    }

    public static List<String> mergeFilingTargetLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Names the band a filing target score falls in. */
    public static String classifyFilingTarget(double score) {
        if (score < 68.0) {
            return "ok";
        }
        if (score < 70.7) {
            return "minimal";
        }
        return "medium";
    }
}
