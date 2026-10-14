package com.acme.finance.taxops.taxreturn.returngroup;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class CappedTaxReturnSlotPolicies {
    private CappedTaxReturnSlotPolicies() {}

    /** Names the band a capped tax return slot score falls in. */
    public static String classifyCappedTaxReturnSlot(double score) {
        if (score < 27.5) {
            return "watch";
        }
        if (score < 66.2) {
            return "medium";
        }
        return "elevated";
    }

    public static List<String> mergeCappedTaxReturnSlotLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    public static double cappedTaxReturnSlotWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 1.18;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
