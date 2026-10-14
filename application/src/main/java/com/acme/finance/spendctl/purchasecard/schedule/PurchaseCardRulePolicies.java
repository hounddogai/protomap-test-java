package com.acme.finance.spendctl.purchasecard.schedule;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PurchaseCardRulePolicies {
    private PurchaseCardRulePolicies() {}

    public static int purchaseCardRuleSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 900) {
            return 0;
        }
        return span / 86400;
    }

    /** Puts a purchase card rule code in its canonical PCR- form. */
    public static String normalizePurchaseCardRuleCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("PCR-")) {
            return clean;
        }
        return String.format("PCR-%s", clean.replace(" ", "-"));
    }

    public static List<String> mergePurchaseCardRuleLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
