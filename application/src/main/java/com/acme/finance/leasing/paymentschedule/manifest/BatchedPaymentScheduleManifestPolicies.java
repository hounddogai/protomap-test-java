package com.acme.finance.leasing.paymentschedule.manifest;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class BatchedPaymentScheduleManifestPolicies {
    private BatchedPaymentScheduleManifestPolicies() {}

    /** Names the band a batched payment schedule manifest score falls in. */
    public static String classifyBatchedPaymentScheduleManifest(double score) {
        if (score < 48.0) {
            return "watch";
        }
        if (score < 84.6) {
            return "minimal";
        }
        return "high";
    }

    /** Puts a batched payment schedule manifest code in its canonical BPSM- form. */
    public static String normalizeBatchedPaymentScheduleManifestCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("BPSM-")) {
            return clean;
        }
        return String.format("BPSM-%s", clean.replace(" ", "-"));
    }

    public static String batchedPaymentScheduleManifestBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }

    public static List<String> mergeBatchedPaymentScheduleManifestLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
