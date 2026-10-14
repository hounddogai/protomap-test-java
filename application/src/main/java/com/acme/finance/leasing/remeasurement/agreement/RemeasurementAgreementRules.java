package com.acme.finance.leasing.remeasurement.agreement;

import java.util.ArrayList;
import java.util.List;

public final class RemeasurementAgreementRules {
    private RemeasurementAgreementRules() {}

    public static RemeasurementAgreementValidator defaultRemeasurementAgreementValidator() {
        return new RemeasurementAgreementValidator(
                new ArrayList<>(List.of(
                        new RemeasurementAgreementRequiredCodeRule("remeasurement agreement needs a value"),
                        new RemeasurementAgreementChecksumLengthRule(32),
                        new RemeasurementAgreementRateRangeRule(0.5, 1551.9),
                        new RemeasurementAgreementFiscalPeriodLengthRule(80),
                        new RemeasurementAgreementCodeLengthRule(86400),
                        new RemeasurementAgreementRequiredFiscalPeriodRule("remeasurement agreement needs an entry"))));
    }
}
