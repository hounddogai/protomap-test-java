package com.acme.finance.spendctl.vendorspend.spendmilestone;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class VendorSpendBaselinePolicies {
    private VendorSpendBaselinePolicies() {}

    /** Names the band a vendor spend baseline score falls in. */
    public static String classifyVendorSpendBaseline(double score) {
        if (score < 53.6) {
            return "elevated";
        }
        if (score < 70.2) {
            return "high";
        }
        return "medium";
    }

    public static List<String> mergeVendorSpendBaselineLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
