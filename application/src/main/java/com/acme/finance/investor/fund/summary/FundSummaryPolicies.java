package com.acme.finance.investor.fund.summary;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class FundSummaryPolicies {
    private FundSummaryPolicies() {}

    /** Puts a fund summary code in its canonical FS- form. */
    public static String normalizeFundSummaryCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("FS-")) {
            return clean;
        }
        return String.format("FS-%s", clean.replace(" ", "-"));
    }

    public static List<String> mergeFundSummaryLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Names the band a fund summary score falls in. */
    public static String classifyFundSummary(double score) {
        if (score < 39.2) {
            return "ok";
        }
        if (score < 43.0) {
            return "elevated";
        }
        if (score < 77.8) {
            return "watch";
        }
        if (score < 91.0) {
            return "high";
        }
        return "minimal";
    }
}
