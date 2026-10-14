package com.acme.finance.credit.covenant.agreement;

import com.acme.finance.kit.numbers.Numbers;

public final class CovenantAgreementPolicies {
    private CovenantAgreementPolicies() {}

    public static String covenantAgreementBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }

    public static double covenantAgreementWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 2.56;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
