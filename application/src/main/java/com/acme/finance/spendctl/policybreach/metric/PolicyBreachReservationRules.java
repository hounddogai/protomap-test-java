package com.acme.finance.spendctl.policybreach.metric;

import java.util.ArrayList;
import java.util.List;

public final class PolicyBreachReservationRules {
    private PolicyBreachReservationRules() {}

    public static PolicyBreachReservationValidator defaultPolicyBreachReservationValidator() {
        return new PolicyBreachReservationValidator(
                new ArrayList<>(List.of(
                        new PolicyBreachReservationApprovedGuardRule(16),
                        new PolicyBreachReservationCodePrefixRule("Q"),
                        new PolicyBreachReservationRequiredCounterpartyRule("policy breach reservation needs this field"),
                        new PolicyBreachReservationCounterpartyLengthRule(3600),
                        new PolicyBreachReservationRequiredLabelRule("policy breach reservation needs this field"))));
    }
}
