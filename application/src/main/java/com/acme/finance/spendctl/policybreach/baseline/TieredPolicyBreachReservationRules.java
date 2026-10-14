package com.acme.finance.spendctl.policybreach.baseline;

import java.util.ArrayList;
import java.util.List;

public final class TieredPolicyBreachReservationRules {
    private TieredPolicyBreachReservationRules() {}

    public static TieredPolicyBreachReservationValidator defaultTieredPolicyBreachReservationValidator() {
        return new TieredPolicyBreachReservationValidator(
                new ArrayList<>(List.of(
                        new TieredPolicyBreachReservationRequiredChecksumRule("tiered policy breach reservation needs a value"),
                        new TieredPolicyBreachReservationRequiredCodeRule("tiered policy breach reservation needs this field"),
                        new TieredPolicyBreachReservationRequiredLabelRule("tiered policy breach reservation needs this field"))));
    }
}
