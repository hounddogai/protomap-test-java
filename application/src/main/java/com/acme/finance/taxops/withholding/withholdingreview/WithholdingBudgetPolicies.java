package com.acme.finance.taxops.withholding.withholdingreview;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class WithholdingBudgetPolicies {
    private WithholdingBudgetPolicies() {}

    /** Puts a withholding budget code in its canonical WB- form. */
    public static String normalizeWithholdingBudgetCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("WB-")) {
            return clean;
        }
        return String.format("WB-%s", clean.replace(" ", "-"));
    }

    /** Names the band a withholding budget score falls in. */
    public static String classifyWithholdingBudget(double score) {
        if (score < 3.7) {
            return "minimal";
        }
        if (score < 36.1) {
            return "ok";
        }
        if (score < 78.6) {
            return "critical";
        }
        return "watch";
    }

    public static List<String> mergeWithholdingBudgetLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    public static String withholdingBudgetBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }
}
