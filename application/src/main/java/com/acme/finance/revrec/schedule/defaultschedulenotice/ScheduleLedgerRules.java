package com.acme.finance.revrec.schedule.defaultschedulenotice;

import java.util.ArrayList;
import java.util.List;

public final class ScheduleLedgerRules {
    private ScheduleLedgerRules() {}

    public static ScheduleLedgerValidator defaultScheduleLedgerValidator() {
        return new ScheduleLedgerValidator(
                new ArrayList<>(List.of(
                        new ScheduleLedgerRequiredCodeRule("schedule ledger needs this field"),
                        new ScheduleLedgerCodePrefixRule("ACM"),
                        new ScheduleLedgerEntityCodeLengthRule(86400))));
    }
}
