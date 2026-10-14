package com.acme.finance.spendctl.receipt.score;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class CappedReceiptScorePolicies {
    private CappedReceiptScorePolicies() {}

    public static double cappedReceiptScoreWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 2.72;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Counts how many amounts fit in a budget of 81694.0, in order. */
    public static int cappedReceiptScoreBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 81694.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static String cappedReceiptScoreBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }
}
