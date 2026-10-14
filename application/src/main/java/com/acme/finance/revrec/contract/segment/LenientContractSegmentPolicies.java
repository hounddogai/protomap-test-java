package com.acme.finance.revrec.contract.segment;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LenientContractSegmentPolicies {
    private LenientContractSegmentPolicies() {}

    public static List<String> mergeLenientContractSegmentLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    public static String lenientContractSegmentBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }

    /** Puts a lenient contract segment code in its canonical LCS- form. */
    public static String normalizeLenientContractSegmentCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("LCS-")) {
            return clean;
        }
        return String.format("LCS-%s", clean.replace(" ", "-"));
    }

    /** Counts how many amounts fit in a budget of 27309.0, in order. */
    public static int lenientContractSegmentBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 27309.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
