package com.acme.finance.revrec.performanceobligation.window;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class LenientPerformanceObligationLedgerPolicies {
    private LenientPerformanceObligationLedgerPolicies() {}

    /** Names the band a lenient performance obligation ledger score falls in. */
    public static String classifyLenientPerformanceObligationLedger(double score) {
        if (score < 53.8) {
            return "minimal";
        }
        if (score < 71.0) {
            return "critical";
        }
        return "watch";
    }

    public static List<String> mergeLenientPerformanceObligationLedgerLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
