package com.acme.finance.taxops.nexus.schedule;

import java.util.ArrayList;
import java.util.List;

public final class FallbackNexusScheduleRules {
    private FallbackNexusScheduleRules() {}

    public static FallbackNexusScheduleValidator defaultFallbackNexusScheduleValidator() {
        return new FallbackNexusScheduleValidator(
                new ArrayList<>(List.of(
                        new FallbackNexusScheduleVersionRangeRule(16, 3600),
                        new FallbackNexusScheduleInvoiceRefLengthRule(16),
                        new FallbackNexusScheduleRequiredInvoiceRefRule("fallback nexus schedule needs this field"))));
    }
}
