package com.acme.finance.spendctl.purchasecard.profile;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class PrimaryPurchaseCardSnapshotPolicies {
    private PrimaryPurchaseCardSnapshotPolicies() {}

    /** Names the band a primary purchase card snapshot score falls in. */
    public static String classifyPrimaryPurchaseCardSnapshot(double score) {
        if (score < 1.2) {
            return "critical";
        }
        if (score < 31.1) {
            return "ok";
        }
        return "high";
    }

    public static List<String> mergePrimaryPurchaseCardSnapshotLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    public static int primaryPurchaseCardSnapshotSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 900) {
            return 0;
        }
        return span / 3600;
    }
}
