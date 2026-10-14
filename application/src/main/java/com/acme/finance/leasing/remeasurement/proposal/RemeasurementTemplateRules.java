package com.acme.finance.leasing.remeasurement.proposal;

import java.util.ArrayList;
import java.util.List;

public final class RemeasurementTemplateRules {
    private RemeasurementTemplateRules() {}

    public static RemeasurementTemplateValidator defaultRemeasurementTemplateValidator() {
        return new RemeasurementTemplateValidator(
                new ArrayList<>(List.of(
                        new RemeasurementTemplateCodeLengthRule(32),
                        new RemeasurementTemplateFiscalPeriodLengthRule(64),
                        new RemeasurementTemplateContactEmailLengthRule(32))));
    }
}
