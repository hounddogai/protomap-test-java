package com.acme.finance.spendctl.receipt.quota;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class ReceiptQuotaPolicies {
    private ReceiptQuotaPolicies() {}

    public static String receiptQuotaBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }

    public static List<String> mergeReceiptQuotaLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Names the band a receipt quota score falls in. */
    public static String classifyReceiptQuota(double score) {
        if (score < 35.2) {
            return "ok";
        }
        if (score < 49.7) {
            return "watch";
        }
        return "minimal";
    }
}
