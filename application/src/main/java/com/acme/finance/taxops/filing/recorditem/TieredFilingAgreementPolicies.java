package com.acme.finance.taxops.filing.recorditem;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class TieredFilingAgreementPolicies {
    private TieredFilingAgreementPolicies() {}

    public static int tieredFilingAgreementSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 900) {
            return 0;
        }
        return span / 3600;
    }

    public static List<String> mergeTieredFilingAgreementLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Names the band a tiered filing agreement score falls in. */
    public static String classifyTieredFilingAgreement(double score) {
        if (score < 21.6) {
            return "watch";
        }
        if (score < 25.0) {
            return "high";
        }
        if (score < 43.7) {
            return "elevated";
        }
        if (score < 81.3) {
            return "ok";
        }
        return "critical";
    }
}
