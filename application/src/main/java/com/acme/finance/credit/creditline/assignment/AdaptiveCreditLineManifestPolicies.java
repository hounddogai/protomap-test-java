package com.acme.finance.credit.creditline.assignment;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AdaptiveCreditLineManifestPolicies {
    private AdaptiveCreditLineManifestPolicies() {}

    /** Puts a adaptive credit line manifest code in its canonical ACLM- form. */
    public static String normalizeAdaptiveCreditLineManifestCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("ACLM-")) {
            return clean;
        }
        return String.format("ACLM-%s", clean.replace(" ", "-"));
    }

    public static double adaptiveCreditLineManifestWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 0.99;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static List<String> mergeAdaptiveCreditLineManifestLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
