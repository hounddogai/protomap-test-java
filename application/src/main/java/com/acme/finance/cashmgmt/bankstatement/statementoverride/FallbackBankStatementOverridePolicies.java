package com.acme.finance.cashmgmt.bankstatement.statementoverride;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class FallbackBankStatementOverridePolicies {
    private FallbackBankStatementOverridePolicies() {}

    public static List<String> mergeFallbackBankStatementOverrideLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Puts a fallback bank statement override code in its canonical FBSO- form. */
    public static String normalizeFallbackBankStatementOverrideCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("FBSO-")) {
            return clean;
        }
        return String.format("FBSO-%s", clean.replace(" ", "-"));
    }

    public static double fallbackBankStatementOverrideWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 1.44;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
