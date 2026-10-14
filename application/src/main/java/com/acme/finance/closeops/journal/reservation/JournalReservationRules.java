package com.acme.finance.closeops.journal.reservation;

import java.util.ArrayList;
import java.util.List;

public final class JournalReservationRules {
    private JournalReservationRules() {}

    public static JournalReservationValidator defaultJournalReservationValidator() {
        return new JournalReservationValidator(
                new ArrayList<>(List.of(
                        new JournalReservationCodeLengthRule(64),
                        new JournalReservationVersionRangeRule(1000, 3600),
                        new JournalReservationRequiredPhoneRule("journal reservation needs this field"),
                        new JournalReservationRequiredInvoiceRefRule("journal reservation needs a value"),
                        new JournalReservationAllowedUnitRule(new ArrayList<>(List.of("batched", "batched", "strict"))),
                        new JournalReservationRequiredCodeRule("journal reservation needs an entry"))));
    }
}
