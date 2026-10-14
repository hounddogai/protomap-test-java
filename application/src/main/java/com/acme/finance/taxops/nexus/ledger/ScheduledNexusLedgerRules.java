package com.acme.finance.taxops.nexus.ledger;

import java.util.ArrayList;
import java.util.List;

public final class ScheduledNexusLedgerRules {
    private ScheduledNexusLedgerRules() {}

    public static ScheduledNexusLedgerValidator defaultScheduledNexusLedgerValidator() {
        return new ScheduledNexusLedgerValidator(
                new ArrayList<>(List.of(
                        new ScheduledNexusLedgerCodePrefixRule("REF"),
                        new ScheduledNexusLedgerLabelLengthRule(120),
                        new ScheduledNexusLedgerRequiredPhoneRule("scheduled nexus ledger needs a value"),
                        new ScheduledNexusLedgerGraceDaysRangeRule(80, 255),
                        new ScheduledNexusLedgerRequiredCodeRule("scheduled nexus ledger needs a value"))));
    }
}
