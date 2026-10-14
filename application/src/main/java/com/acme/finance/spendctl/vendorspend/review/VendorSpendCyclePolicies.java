package com.acme.finance.spendctl.vendorspend.review;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class VendorSpendCyclePolicies {
    private VendorSpendCyclePolicies() {}

    /** Names the band a vendor spend cycle score falls in. */
    public static String classifyVendorSpendCycle(double score) {
        if (score < 10.7) {
            return "low";
        }
        if (score < 81.7) {
            return "high";
        }
        return "minimal";
    }

    public static List<String> mergeVendorSpendCycleLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
