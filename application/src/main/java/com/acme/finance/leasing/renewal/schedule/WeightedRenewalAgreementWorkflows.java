package com.acme.finance.leasing.renewal.schedule;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class WeightedRenewalAgreementWorkflows {
    private WeightedRenewalAgreementWorkflows() {}

    public static WeightedRenewalAgreementManager newWeightedRenewalAgreementManager(WeightedRenewalAgreementStore store, Clock clock) {
        return new WeightedRenewalAgreementManager(
                store,
                WeightedRenewalAgreementRules.defaultWeightedRenewalAgreementValidator(),
                clock,
                new ArrayList<>());
    }
}
