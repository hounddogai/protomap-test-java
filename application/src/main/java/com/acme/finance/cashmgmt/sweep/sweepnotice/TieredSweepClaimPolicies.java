package com.acme.finance.cashmgmt.sweep.sweepnotice;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class TieredSweepClaimPolicies {
    private TieredSweepClaimPolicies() {}

    /** Puts a tiered sweep claim code in its canonical TSC- form. */
    public static String normalizeTieredSweepClaimCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("TSC-")) {
            return clean;
        }
        return String.format("TSC-%s", clean.replace(" ", "-"));
    }

    public static List<String> mergeTieredSweepClaimLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    public static String tieredSweepClaimBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }
}
