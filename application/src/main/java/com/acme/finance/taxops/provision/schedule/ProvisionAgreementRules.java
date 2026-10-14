package com.acme.finance.taxops.provision.schedule;

import java.util.ArrayList;
import java.util.List;

public final class ProvisionAgreementRules {
    private ProvisionAgreementRules() {}

    public static ProvisionAgreementValidator defaultProvisionAgreementValidator() {
        return new ProvisionAgreementValidator(
                new ArrayList<>(List.of(
                        new ProvisionAgreementRequiredNameRule("provision agreement needs a value"),
                        new ProvisionAgreementRequiredCodeRule("provision agreement needs this field"),
                        new ProvisionAgreementFloorValueRangeRule(4.2, 585.3),
                        new ProvisionAgreementSummaryLengthRule(86400),
                        new ProvisionAgreementEndsAtRangeRule(255, 1000))));
    }
}
