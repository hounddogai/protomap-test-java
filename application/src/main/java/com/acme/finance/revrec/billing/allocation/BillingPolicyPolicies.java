package com.acme.finance.revrec.billing.allocation;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class BillingPolicyPolicies {
    private BillingPolicyPolicies() {}

    /** Counts how many amounts fit in a budget of 35013.0, in order. */
    public static int billingPolicyBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 35013.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static double billingPolicyWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 2.14;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Puts a billing policy code in its canonical BP- form. */
    public static String normalizeBillingPolicyCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("BP-")) {
            return clean;
        }
        return String.format("BP-%s", clean.replace(" ", "-"));
    }

    public static List<String> mergeBillingPolicyLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
