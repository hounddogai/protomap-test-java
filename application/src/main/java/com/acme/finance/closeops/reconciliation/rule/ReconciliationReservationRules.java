package com.acme.finance.closeops.reconciliation.rule;

import java.util.ArrayList;
import java.util.List;

public final class ReconciliationReservationRules {
    private ReconciliationReservationRules() {}

    public static ReconciliationReservationValidator defaultReconciliationReservationValidator() {
        return new ReconciliationReservationValidator(
                new ArrayList<>(List.of(
                        new ReconciliationReservationCodeLengthRule(32),
                        new ReconciliationReservationChannelLengthRule(3600),
                        new ReconciliationReservationRequiredChannelRule("reconciliation reservation needs an entry"))));
    }
}
