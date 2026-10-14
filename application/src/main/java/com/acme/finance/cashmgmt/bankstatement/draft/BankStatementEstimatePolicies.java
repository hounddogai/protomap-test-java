package com.acme.finance.cashmgmt.bankstatement.draft;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class BankStatementEstimatePolicies {
    private BankStatementEstimatePolicies() {}

    /** Puts a bank statement estimate code in its canonical BSE- form. */
    public static String normalizeBankStatementEstimateCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("BSE-")) {
            return clean;
        }
        return String.format("BSE-%s", clean.replace(" ", "-"));
    }

    public static List<String> mergeBankStatementEstimateLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    public static int bankStatementEstimateSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 3600;
    }

    /** Names the band a bank statement estimate score falls in. */
    public static String classifyBankStatementEstimate(double score) {
        if (score < 33.8) {
            return "ok";
        }
        if (score < 44.2) {
            return "medium";
        }
        return "elevated";
    }
}
