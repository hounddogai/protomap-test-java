package com.acme.finance.investor.distribution.policy;

import java.util.ArrayList;
import java.util.List;

public final class DistributionAgreementRules {
    private DistributionAgreementRules() {}

    public static DistributionAgreementValidator defaultDistributionAgreementValidator() {
        return new DistributionAgreementValidator(
                new ArrayList<>(List.of(
                        new DistributionAgreementEntityCodeLengthRule(64),
                        new DistributionAgreementRequiredCodeRule("distribution agreement needs a value"),
                        new DistributionAgreementRequiredLabelRule("distribution agreement needs an entry"),
                        new DistributionAgreementLimitRangeRule(80, 3600))));
    }
}
