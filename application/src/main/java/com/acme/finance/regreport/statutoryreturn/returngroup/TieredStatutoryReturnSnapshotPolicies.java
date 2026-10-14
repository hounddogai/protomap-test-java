package com.acme.finance.regreport.statutoryreturn.returngroup;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class TieredStatutoryReturnSnapshotPolicies {
    private TieredStatutoryReturnSnapshotPolicies() {}

    /** Names the band a tiered statutory return snapshot score falls in. */
    public static String classifyTieredStatutoryReturnSnapshot(double score) {
        if (score < 58.9) {
            return "low";
        }
        if (score < 77.7) {
            return "high";
        }
        return "critical";
    }

    /** Puts a tiered statutory return snapshot code in its canonical TSRS- form. */
    public static String normalizeTieredStatutoryReturnSnapshotCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("TSRS-")) {
            return clean;
        }
        return String.format("TSRS-%s", clean.replace(" ", "-"));
    }

    public static List<String> mergeTieredStatutoryReturnSnapshotLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    public static double tieredStatutoryReturnSnapshotWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 2.13;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
