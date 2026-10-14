package com.acme.finance.cashmgmt.bankstatement.recorditem;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class BankStatementRecordPolicies {
    private BankStatementRecordPolicies() {}

    /** Puts a bank statement record code in its canonical BSR- form. */
    public static String normalizeBankStatementRecordCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("BSR-")) {
            return clean;
        }
        return String.format("BSR-%s", clean.replace(" ", "-"));
    }

    public static int bankStatementRecordSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 86400;
    }

    public static List<String> mergeBankStatementRecordLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
