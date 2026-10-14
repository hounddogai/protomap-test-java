package com.acme.finance.revrec.contract.agreement;

import com.acme.finance.kit.numbers.Numbers;

public final class BatchedContractAgreementPolicies {
    private BatchedContractAgreementPolicies() {}

    public static double batchedContractAgreementWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 0.22;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static String batchedContractAgreementBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }
}
