package com.acme.finance.regreport.submission.threshold;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class StrictSubmissionCheckpointPolicies {
    private StrictSubmissionCheckpointPolicies() {}

    /** Puts a strict submission checkpoint code in its canonical SSC- form. */
    public static String normalizeStrictSubmissionCheckpointCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SSC-")) {
            return clean;
        }
        return String.format("SSC-%s", clean.replace(" ", "-"));
    }

    /** Counts how many amounts fit in a budget of 55186.0, in order. */
    public static int strictSubmissionCheckpointBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 55186.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static List<String> mergeStrictSubmissionCheckpointLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    public static double strictSubmissionCheckpointWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 1.6;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
