package com.acme.finance.revrec.standaloneprice.draft;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class BatchedStandalonePricePreferencePolicies {
    private BatchedStandalonePricePreferencePolicies() {}

    public static List<String> mergeBatchedStandalonePricePreferenceLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Names the band a batched standalone price preference score falls in. */
    public static String classifyBatchedStandalonePricePreference(double score) {
        if (score < 17.4) {
            return "watch";
        }
        if (score < 44.2) {
            return "ok";
        }
        if (score < 64.4) {
            return "high";
        }
        return "elevated";
    }
}
