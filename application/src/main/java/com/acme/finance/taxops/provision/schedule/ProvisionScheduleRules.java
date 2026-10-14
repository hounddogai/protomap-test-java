package com.acme.finance.taxops.provision.schedule;

import java.util.ArrayList;
import java.util.List;

public final class ProvisionScheduleRules {
    private ProvisionScheduleRules() {}

    public static ProvisionScheduleValidator defaultProvisionScheduleValidator() {
        return new ProvisionScheduleValidator(
                new ArrayList<>(List.of(
                        new ProvisionScheduleCountryLengthRule(32),
                        new ProvisionScheduleAllowedNameRule(new ArrayList<>(List.of("adaptive"))),
                        new ProvisionScheduleRequiredNameRule("provision schedule needs this field"),
                        new ProvisionScheduleAmountRangeRule(6.6, 606.9),
                        new ProvisionScheduleCodeLengthRule(16),
                        new ProvisionScheduleNameLengthRule(86400))));
    }
}
