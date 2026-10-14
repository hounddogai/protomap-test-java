package com.acme.finance.taxops.provision.provisionprofile;

import java.util.ArrayList;
import java.util.List;

public final class RollingProvisionAgreementRules {
    private RollingProvisionAgreementRules() {}

    public static RollingProvisionAgreementValidator defaultRollingProvisionAgreementValidator() {
        return new RollingProvisionAgreementValidator(
                new ArrayList<>(List.of(
                        new RollingProvisionAgreementRequiredNameRule("rolling provision agreement needs a value"),
                        new RollingProvisionAgreementCodeLengthRule(1000),
                        new RollingProvisionAgreementTimezoneLengthRule(32),
                        new RollingProvisionAgreementRequiredCodeRule("rolling provision agreement needs an entry"))));
    }
}
