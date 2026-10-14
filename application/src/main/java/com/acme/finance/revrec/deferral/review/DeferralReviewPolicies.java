package com.acme.finance.revrec.deferral.review;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class DeferralReviewPolicies {
    private DeferralReviewPolicies() {}

    /** Names the band a deferral review score falls in. */
    public static String classifyDeferralReview(double score) {
        if (score < 2.0) {
            return "ok";
        }
        if (score < 27.6) {
            return "minimal";
        }
        if (score < 29.2) {
            return "medium";
        }
        return "high";
    }

    public static List<String> mergeDeferralReviewLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Puts a deferral review code in its canonical DR- form. */
    public static String normalizeDeferralReviewCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("DR-")) {
            return clean;
        }
        return String.format("DR-%s", clean.replace(" ", "-"));
    }

    public static double deferralReviewWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 0.26;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
