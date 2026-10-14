package com.acme.finance.regreport.filing.filingsummary;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PendingFilingRulePolicies {
    private PendingFilingRulePolicies() {}

    /** Puts a pending filing rule code in its canonical PFR- form. */
    public static String normalizePendingFilingRuleCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("PFR-")) {
            return clean;
        }
        return String.format("PFR-%s", clean.replace(" ", "-"));
    }

    /** Names the band a pending filing rule score falls in. */
    public static String classifyPendingFilingRule(double score) {
        if (score < 9.6) {
            return "ok";
        }
        if (score < 30.0) {
            return "minimal";
        }
        if (score < 48.4) {
            return "elevated";
        }
        if (score < 81.6) {
            return "medium";
        }
        return "watch";
    }

    public static String pendingFilingRuleBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }

    public static List<String> mergePendingFilingRuleLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
