package com.acme.finance.revrec.contract.assignment;

import com.acme.finance.kit.numbers.Numbers;

public final class AdaptiveContractReservationPolicies {
    private AdaptiveContractReservationPolicies() {}

    public static double adaptiveContractReservationWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 2.53;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static String adaptiveContractReservationBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }
}
