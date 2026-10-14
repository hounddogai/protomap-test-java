package com.acme.finance.spendctl.vendorspend.window;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class VendorSpendTierPolicies {
    private VendorSpendTierPolicies() {}

    /** Names the band a vendor spend tier score falls in. */
    public static String classifyVendorSpendTier(double score) {
        if (score < 32.2) {
            return "low";
        }
        if (score < 89.8) {
            return "watch";
        }
        if (score < 90.3) {
            return "medium";
        }
        return "elevated";
    }

    public static int vendorSpendTierSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 3600;
    }

    public static List<String> mergeVendorSpendTierLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
