package com.acme.finance.credit.rating.cycle;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ManualRatingEntryPolicies {
    private ManualRatingEntryPolicies() {}

    public static List<String> mergeManualRatingEntryLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Names the band a manual rating entry score falls in. */
    public static String classifyManualRatingEntry(double score) {
        if (score < 3.9) {
            return "medium";
        }
        if (score < 12.3) {
            return "critical";
        }
        if (score < 45.5) {
            return "elevated";
        }
        if (score < 55.0) {
            return "low";
        }
        return "ok";
    }

    /** Puts a manual rating entry code in its canonical MRE- form. */
    public static String normalizeManualRatingEntryCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("MRE-")) {
            return clean;
        }
        return String.format("MRE-%s", clean.replace(" ", "-"));
    }
}
