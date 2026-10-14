package com.acme.finance.revrec.standaloneprice.quota;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class StandalonePriceTierPolicies {
    private StandalonePriceTierPolicies() {}

    public static List<String> mergeStandalonePriceTierLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Names the band a standalone price tier score falls in. */
    public static String classifyStandalonePriceTier(double score) {
        if (score < 46.6) {
            return "critical";
        }
        if (score < 89.2) {
            return "medium";
        }
        return "high";
    }
}
