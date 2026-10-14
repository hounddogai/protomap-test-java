package com.acme.finance.spendctl.receipt.score;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class ReceiptReservationPolicies {
    private ReceiptReservationPolicies() {}

    /** Names the band a receipt reservation score falls in. */
    public static String classifyReceiptReservation(double score) {
        if (score < 6.0) {
            return "medium";
        }
        if (score < 16.2) {
            return "low";
        }
        if (score < 24.7) {
            return "critical";
        }
        if (score < 85.6) {
            return "minimal";
        }
        return "ok";
    }

    public static List<String> mergeReceiptReservationLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
