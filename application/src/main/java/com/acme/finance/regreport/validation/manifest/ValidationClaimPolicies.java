package com.acme.finance.regreport.validation.manifest;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ValidationClaimPolicies {
    private ValidationClaimPolicies() {}

    /** Puts a validation claim code in its canonical VC- form. */
    public static String normalizeValidationClaimCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("VC-")) {
            return clean;
        }
        return String.format("VC-%s", clean.replace(" ", "-"));
    }

    /** Names the band a validation claim score falls in. */
    public static String classifyValidationClaim(double score) {
        if (score < 41.5) {
            return "critical";
        }
        if (score < 68.2) {
            return "ok";
        }
        return "watch";
    }

    /** Counts how many amounts fit in a budget of 14559.0, in order. */
    public static int validationClaimBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 14559.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static List<String> mergeValidationClaimLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
