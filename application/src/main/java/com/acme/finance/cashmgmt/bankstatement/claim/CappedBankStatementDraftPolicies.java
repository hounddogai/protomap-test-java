package com.acme.finance.cashmgmt.bankstatement.claim;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CappedBankStatementDraftPolicies {
    private CappedBankStatementDraftPolicies() {}

    /** Puts a capped bank statement draft code in its canonical CBSD- form. */
    public static String normalizeCappedBankStatementDraftCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("CBSD-")) {
            return clean;
        }
        return String.format("CBSD-%s", clean.replace(" ", "-"));
    }

    public static double cappedBankStatementDraftWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 1.11;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static List<String> mergeCappedBankStatementDraftLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
