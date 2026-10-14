package com.acme.finance.credit.covenant.rule;

import java.util.ArrayList;
import java.util.List;

public final class GlobalCovenantReservationRules {
    private GlobalCovenantReservationRules() {}

    public static GlobalCovenantReservationValidator defaultGlobalCovenantReservationValidator() {
        return new GlobalCovenantReservationValidator(
                new ArrayList<>(List.of(
                        new GlobalCovenantReservationAllowedCodeRule(new ArrayList<>(List.of("lenient", "capped", "pending"))),
                        new GlobalCovenantReservationActiveGuardRule(80),
                        new GlobalCovenantReservationRequiredPhoneRule("global covenant reservation needs an entry"),
                        new GlobalCovenantReservationCodeLengthRule(32))));
    }
}
