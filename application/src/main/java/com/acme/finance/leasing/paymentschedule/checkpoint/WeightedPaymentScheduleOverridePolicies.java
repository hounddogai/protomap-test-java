package com.acme.finance.leasing.paymentschedule.checkpoint;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class WeightedPaymentScheduleOverridePolicies {
    private WeightedPaymentScheduleOverridePolicies() {}

    /** Puts a weighted payment schedule override code in its canonical WPSO- form. */
    public static String normalizeWeightedPaymentScheduleOverrideCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("WPSO-")) {
            return clean;
        }
        return String.format("WPSO-%s", clean.replace(" ", "-"));
    }

    public static List<String> mergeWeightedPaymentScheduleOverrideLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    public static String weightedPaymentScheduleOverrideBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }

    public static int weightedPaymentScheduleOverrideSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 86400;
    }
}
