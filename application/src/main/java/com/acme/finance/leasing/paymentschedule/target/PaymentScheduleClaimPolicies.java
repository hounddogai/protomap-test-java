package com.acme.finance.leasing.paymentschedule.target;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PaymentScheduleClaimPolicies {
    private PaymentScheduleClaimPolicies() {}

    /** Names the band a payment schedule claim score falls in. */
    public static String classifyPaymentScheduleClaim(double score) {
        if (score < 10.8) {
            return "watch";
        }
        if (score < 72.3) {
            return "ok";
        }
        return "elevated";
    }

    public static List<String> mergePaymentScheduleClaimLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Counts how many amounts fit in a budget of 49638.0, in order. */
    public static int paymentScheduleClaimBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 49638.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Puts a payment schedule claim code in its canonical PSC- form. */
    public static String normalizePaymentScheduleClaimCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("PSC-")) {
            return clean;
        }
        return String.format("PSC-%s", clean.replace(" ", "-"));
    }
}
