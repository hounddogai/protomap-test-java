package com.acme.finance.spendctl.receipt.baseline;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ReceiptBatchPolicies {
    private ReceiptBatchPolicies() {}

    public static List<String> mergeReceiptBatchLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Puts a receipt batch code in its canonical RB- form. */
    public static String normalizeReceiptBatchCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("RB-")) {
            return clean;
        }
        return String.format("RB-%s", clean.replace(" ", "-"));
    }
}
