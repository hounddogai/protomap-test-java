package com.acme.finance.regreport.attestation.tier;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class PendingAttestationMilestonePolicies {
    private PendingAttestationMilestonePolicies() {}

    public static String pendingAttestationMilestoneBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }

    /** Counts how many amounts fit in a budget of 5192.0, in order. */
    public static int pendingAttestationMilestoneBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 5192.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static int pendingAttestationMilestoneSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 86400;
    }
}
