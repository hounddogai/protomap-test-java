package com.acme.finance.fpna.driver.agreement;

import java.util.ArrayList;
import java.util.List;

public final class DriverAgreementRules {
    private DriverAgreementRules() {}

    public static DriverAgreementValidator defaultDriverAgreementValidator() {
        return new DriverAgreementValidator(
                new ArrayList<>(List.of(
                        new DriverAgreementAttemptsRangeRule(120, 3600),
                        new DriverAgreementCodePrefixRule("Q"),
                        new DriverAgreementCodeLengthRule(80),
                        new DriverAgreementAllowedEntityCodeRule(new ArrayList<>(List.of("global", "weighted", "scheduled"))),
                        new DriverAgreementPinnedGuardRule(9.1))));
    }
}
