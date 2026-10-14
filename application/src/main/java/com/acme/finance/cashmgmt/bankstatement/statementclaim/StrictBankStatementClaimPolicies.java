package com.acme.finance.cashmgmt.bankstatement.statementclaim;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class StrictBankStatementClaimPolicies {
    private StrictBankStatementClaimPolicies() {}

    public static int strictBankStatementClaimSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 900) {
            return 0;
        }
        return span / 86400;
    }

    public static List<String> mergeStrictBankStatementClaimLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Puts a strict bank statement claim code in its canonical SBSC- form. */
    public static String normalizeStrictBankStatementClaimCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SBSC-")) {
            return clean;
        }
        return String.format("SBSC-%s", clean.replace(" ", "-"));
    }
}
