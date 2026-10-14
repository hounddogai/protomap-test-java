package com.acme.finance.fpna.driver.driveragreement;

import java.util.ArrayList;
import java.util.List;

public final class CappedDriverAgreementRules {
    private CappedDriverAgreementRules() {}

    public static CappedDriverAgreementValidator defaultCappedDriverAgreementValidator() {
        return new CappedDriverAgreementValidator(
                new ArrayList<>(List.of(
                        new CappedDriverAgreementRequiredSummaryRule("capped driver agreement needs this field"),
                        new CappedDriverAgreementTitleLengthRule(16),
                        new CappedDriverAgreementRequiredTitleRule("capped driver agreement needs an entry"),
                        new CappedDriverAgreementRequiredExternalRefRule("capped driver agreement needs an entry"),
                        new CappedDriverAgreementSummaryLengthRule(1000),
                        new CappedDriverAgreementUpdatedAtRangeRule(16, 3600))));
    }
}
