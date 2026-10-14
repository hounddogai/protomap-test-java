package com.acme.finance.leasing.rightofuse.manifest;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RightOfUseManifestPolicies {
    private RightOfUseManifestPolicies() {}

    /** Names the band a right of use manifest score falls in. */
    public static String classifyRightOfUseManifest(double score) {
        if (score < 57.2) {
            return "elevated";
        }
        if (score < 66.4) {
            return "watch";
        }
        return "medium";
    }

    /** Puts a right of use manifest code in its canonical ROUM- form. */
    public static String normalizeRightOfUseManifestCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("ROUM-")) {
            return clean;
        }
        return String.format("ROUM-%s", clean.replace(" ", "-"));
    }

    public static List<String> mergeRightOfUseManifestLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    public static String rightOfUseManifestBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }
}
