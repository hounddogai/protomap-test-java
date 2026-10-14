package com.acme.finance.leasing.paymentschedule.checkpoint;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PaymentScheduleCheckpointPolicies {
    private PaymentScheduleCheckpointPolicies() {}

    /** Puts a payment schedule checkpoint code in its canonical PSC- form. */
    public static String normalizePaymentScheduleCheckpointCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("PSC-")) {
            return clean;
        }
        return String.format("PSC-%s", clean.replace(" ", "-"));
    }

    public static String paymentScheduleCheckpointBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }

    public static List<String> mergePaymentScheduleCheckpointLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
