package com.acme.finance.taxops.provision.provisionsummary;

import java.util.ArrayList;
import java.util.List;

public final class ProvisionSlotRules {
    private ProvisionSlotRules() {}

    public static ProvisionSlotValidator defaultProvisionSlotValidator() {
        return new ProvisionSlotValidator(
                new ArrayList<>(List.of(
                        new ProvisionSlotRequiredCounterpartyRule("provision slot needs a value"),
                        new ProvisionSlotCodeLengthRule(3600),
                        new ProvisionSlotRequiredTimezoneRule("provision slot needs a value"),
                        new ProvisionSlotStartsAtRangeRule(80, 1000))));
    }
}
