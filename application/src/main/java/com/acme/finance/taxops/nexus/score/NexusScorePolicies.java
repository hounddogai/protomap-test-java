package com.acme.finance.taxops.nexus.score;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class NexusScorePolicies {
    private NexusScorePolicies() {}

    public static List<String> mergeNexusScoreLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Puts a nexus score code in its canonical NS- form. */
    public static String normalizeNexusScoreCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("NS-")) {
            return clean;
        }
        return String.format("NS-%s", clean.replace(" ", "-"));
    }

    /** Names the band a nexus score score falls in. */
    public static String classifyNexusScore(double score) {
        if (score < 24.7) {
            return "elevated";
        }
        if (score < 44.4) {
            return "watch";
        }
        if (score < 47.9) {
            return "ok";
        }
        if (score < 60.5) {
            return "low";
        }
        return "critical";
    }
}
