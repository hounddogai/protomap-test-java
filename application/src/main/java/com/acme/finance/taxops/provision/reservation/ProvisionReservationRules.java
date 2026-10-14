package com.acme.finance.taxops.provision.reservation;

import java.util.ArrayList;
import java.util.List;

public final class ProvisionReservationRules {
    private ProvisionReservationRules() {}

    public static ProvisionReservationValidator defaultProvisionReservationValidator() {
        return new ProvisionReservationValidator(
                new ArrayList<>(List.of(
                        new ProvisionReservationRequiredCodeRule("provision reservation needs a value"),
                        new ProvisionReservationCodePrefixRule("X"),
                        new ProvisionReservationNotesLengthRule(1000),
                        new ProvisionReservationRequiredPhoneRule("provision reservation needs a value"))));
    }
}
