package com.acme.finance.taxops.provision.summary;

import java.util.ArrayList;
import java.util.List;

public final class LenientProvisionCycleRules {
    private LenientProvisionCycleRules() {}

    public static LenientProvisionCycleValidator defaultLenientProvisionCycleValidator() {
        return new LenientProvisionCycleValidator(
                new ArrayList<>(List.of(
                        new LenientProvisionCycleTenorDaysRangeRule(32, 64),
                        new LenientProvisionCycleAllowedNameRule(new ArrayList<>(List.of("fallback", "weighted"))),
                        new LenientProvisionCycleRequiredNameRule("lenient provision cycle needs this field"),
                        new LenientProvisionCycleCeilingRangeRule(7.0, 1878.2),
                        new LenientProvisionCycleNameLengthRule(3600),
                        new LenientProvisionCycleRequiredCodeRule("lenient provision cycle needs this field"))));
    }
}
