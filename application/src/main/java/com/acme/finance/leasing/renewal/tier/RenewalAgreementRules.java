package com.acme.finance.leasing.renewal.tier;

import java.util.ArrayList;
import java.util.List;

public final class RenewalAgreementRules {
    private RenewalAgreementRules() {}

    public static RenewalAgreementValidator defaultRenewalAgreementValidator() {
        return new RenewalAgreementValidator(
                new ArrayList<>(List.of(
                        new RenewalAgreementCounterpartyLengthRule(64),
                        new RenewalAgreementCodeLengthRule(3600),
                        new RenewalAgreementFloorValueRangeRule(3.7, 2605.0),
                        new RenewalAgreementRetriesRangeRule(16, 255),
                        new RenewalAgreementAllowedTimezoneRule(new ArrayList<>(List.of("tiered", "batched"))),
                        new RenewalAgreementMaximumRangeRule(3.3, 1115.0))));
    }
}
