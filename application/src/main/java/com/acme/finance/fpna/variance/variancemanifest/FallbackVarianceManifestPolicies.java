package com.acme.finance.fpna.variance.variancemanifest;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class FallbackVarianceManifestPolicies {
    private FallbackVarianceManifestPolicies() {}

    public static List<String> mergeFallbackVarianceManifestLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    public static int fallbackVarianceManifestSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 60;
    }

    /** Counts how many amounts fit in a budget of 38613.0, in order. */
    public static int fallbackVarianceManifestBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 38613.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
