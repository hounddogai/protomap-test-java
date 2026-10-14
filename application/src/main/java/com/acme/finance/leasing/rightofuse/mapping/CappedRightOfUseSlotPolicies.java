package com.acme.finance.leasing.rightofuse.mapping;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class CappedRightOfUseSlotPolicies {
    private CappedRightOfUseSlotPolicies() {}

    public static List<String> mergeCappedRightOfUseSlotLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Names the band a capped right of use slot score falls in. */
    public static String classifyCappedRightOfUseSlot(double score) {
        if (score < 1.3) {
            return "watch";
        }
        if (score < 80.8) {
            return "low";
        }
        return "elevated";
    }

    public static String cappedRightOfUseSlotBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }
}
