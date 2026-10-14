package com.acme.finance.revrec.standaloneprice.adjustment;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class StandalonePriceAdjustmentPolicies {
    private StandalonePriceAdjustmentPolicies() {}

    /** Puts a standalone price adjustment code in its canonical SPA- form. */
    public static String normalizeStandalonePriceAdjustmentCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SPA-")) {
            return clean;
        }
        return String.format("SPA-%s", clean.replace(" ", "-"));
    }

    public static List<String> mergeStandalonePriceAdjustmentLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    public static String standalonePriceAdjustmentBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }
}
