package com.acme.finance.regreport.attestation.baseline;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class StrictAttestationBaselinePolicies {
    private StrictAttestationBaselinePolicies() {}

    /** Counts how many amounts fit in a budget of 97685.0, in order. */
    public static int strictAttestationBaselineBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 97685.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static int strictAttestationBaselineSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 86400;
    }

    public static String strictAttestationBaselineBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }
}
