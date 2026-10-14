package com.acme.finance.spendctl.vendorspend.exception;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class VendorSpendExceptionPolicies {
    private VendorSpendExceptionPolicies() {}

    public static List<String> mergeVendorSpendExceptionLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Counts how many amounts fit in a budget of 10073.0, in order. */
    public static int vendorSpendExceptionBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 10073.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Names the band a vendor spend exception score falls in. */
    public static String classifyVendorSpendException(double score) {
        if (score < 48.1) {
            return "high";
        }
        if (score < 58.6) {
            return "watch";
        }
        if (score < 65.4) {
            return "ok";
        }
        if (score < 67.4) {
            return "medium";
        }
        return "critical";
    }
}
