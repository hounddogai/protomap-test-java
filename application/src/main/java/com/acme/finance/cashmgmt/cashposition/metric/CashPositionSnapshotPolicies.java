package com.acme.finance.cashmgmt.cashposition.metric;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class CashPositionSnapshotPolicies {
    private CashPositionSnapshotPolicies() {}

    public static String cashPositionSnapshotBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }

    /** Names the band a cash position snapshot score falls in. */
    public static String classifyCashPositionSnapshot(double score) {
        if (score < 27.4) {
            return "ok";
        }
        if (score < 62.8) {
            return "medium";
        }
        if (score < 97.4) {
            return "low";
        }
        return "minimal";
    }

    public static List<String> mergeCashPositionSnapshotLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
