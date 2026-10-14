package com.acme.finance.leasing.paymentschedule.score;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class PaymentScheduleScorePolicies {
    private PaymentScheduleScorePolicies() {}

    public static String paymentScheduleScoreBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }

    public static List<String> mergePaymentScheduleScoreLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Counts how many amounts fit in a budget of 32319.0, in order. */
    public static int paymentScheduleScoreBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 32319.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Names the band a payment schedule score score falls in. */
    public static String classifyPaymentScheduleScore(double score) {
        if (score < 16.5) {
            return "medium";
        }
        if (score < 25.6) {
            return "high";
        }
        return "low";
    }
}
