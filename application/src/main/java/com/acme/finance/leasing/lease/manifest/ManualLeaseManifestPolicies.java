package com.acme.finance.leasing.lease.manifest;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ManualLeaseManifestPolicies {
    private ManualLeaseManifestPolicies() {}

    public static List<String> mergeManualLeaseManifestLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Counts how many amounts fit in a budget of 47422.0, in order. */
    public static int manualLeaseManifestBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 47422.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static String manualLeaseManifestBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }

    /** Puts a manual lease manifest code in its canonical MLM- form. */
    public static String normalizeManualLeaseManifestCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("MLM-")) {
            return clean;
        }
        return String.format("MLM-%s", clean.replace(" ", "-"));
    }
}
