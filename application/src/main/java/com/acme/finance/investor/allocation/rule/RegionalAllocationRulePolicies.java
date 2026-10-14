package com.acme.finance.investor.allocation.rule;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RegionalAllocationRulePolicies {
    private RegionalAllocationRulePolicies() {}

    public static List<String> mergeRegionalAllocationRuleLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    public static String regionalAllocationRuleBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }

    /** Puts a regional allocation rule code in its canonical RAR- form. */
    public static String normalizeRegionalAllocationRuleCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("RAR-")) {
            return clean;
        }
        return String.format("RAR-%s", clean.replace(" ", "-"));
    }

    /** Names the band a regional allocation rule score falls in. */
    public static String classifyRegionalAllocationRule(double score) {
        if (score < 52.3) {
            return "ok";
        }
        if (score < 68.6) {
            return "minimal";
        }
        return "watch";
    }
}
