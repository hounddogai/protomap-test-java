package com.acme.finance.cashmgmt.cashposition.draft;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class CashPositionDraftPolicies {
    private CashPositionDraftPolicies() {}

    /** Names the band a cash position draft score falls in. */
    public static String classifyCashPositionDraft(double score) {
        if (score < 20.3) {
            return "high";
        }
        if (score < 30.4) {
            return "minimal";
        }
        if (score < 42.3) {
            return "medium";
        }
        if (score < 51.5) {
            return "low";
        }
        return "watch";
    }

    public static List<String> mergeCashPositionDraftLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
