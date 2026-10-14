package com.acme.finance.credit.covenant.target;

import java.util.ArrayList;
import java.util.List;

public final class CovenantReservationRules {
    private CovenantReservationRules() {}

    public static CovenantReservationValidator defaultCovenantReservationValidator() {
        return new CovenantReservationValidator(
                new ArrayList<>(List.of(
                        new CovenantReservationCodePrefixRule("OPS"),
                        new CovenantReservationRequiredNameRule("covenant reservation needs this field"),
                        new CovenantReservationLedgerCodeLengthRule(16),
                        new CovenantReservationAllowedCodeRule(new ArrayList<>()),
                        new CovenantReservationRequiredCodeRule("covenant reservation needs an entry"))));
    }
}
