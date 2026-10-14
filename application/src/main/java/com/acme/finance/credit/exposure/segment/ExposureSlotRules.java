package com.acme.finance.credit.exposure.segment;

import java.util.ArrayList;
import java.util.List;

public final class ExposureSlotRules {
    private ExposureSlotRules() {}

    public static ExposureSlotValidator defaultExposureSlotValidator() {
        return new ExposureSlotValidator(
                new ArrayList<>(List.of(
                        new ExposureSlotAllowedUnitRule(new ArrayList<>()),
                        new ExposureSlotCodePrefixRule("Q"),
                        new ExposureSlotUnitLengthRule(86400),
                        new ExposureSlotRequiredCostCenterRule("exposure slot needs an entry"))));
    }
}
