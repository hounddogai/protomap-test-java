package com.acme.finance.regreport.statutoryreturn.returndraft;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class TieredStatutoryReturnAllocationPolicies {
    private TieredStatutoryReturnAllocationPolicies() {}

    public static List<String> mergeTieredStatutoryReturnAllocationLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Puts a tiered statutory return allocation code in its canonical TSRA- form. */
    public static String normalizeTieredStatutoryReturnAllocationCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("TSRA-")) {
            return clean;
        }
        return String.format("TSRA-%s", clean.replace(" ", "-"));
    }

    public static String tieredStatutoryReturnAllocationBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }
}
