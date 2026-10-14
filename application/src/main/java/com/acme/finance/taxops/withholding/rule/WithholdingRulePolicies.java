package com.acme.finance.taxops.withholding.rule;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class WithholdingRulePolicies {
    private WithholdingRulePolicies() {}

    public static int withholdingRuleSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 86400;
    }

    /** Puts a withholding rule code in its canonical WR- form. */
    public static String normalizeWithholdingRuleCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("WR-")) {
            return clean;
        }
        return String.format("WR-%s", clean.replace(" ", "-"));
    }

    public static List<String> mergeWithholdingRuleLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
