package com.acme.finance.taxops.taxreturn.recorditem;

import java.util.ArrayList;
import java.util.List;

public final class ScheduledTaxReturnRecordRules {
    private ScheduledTaxReturnRecordRules() {}

    public static ScheduledTaxReturnRecordValidator defaultScheduledTaxReturnRecordValidator() {
        return new ScheduledTaxReturnRecordValidator(
                new ArrayList<>(List.of(
                        new ScheduledTaxReturnRecordCounterpartyLengthRule(1000),
                        new ScheduledTaxReturnRecordRequiredCodeRule("scheduled tax return record needs an entry"),
                        new ScheduledTaxReturnRecordCodeLengthRule(64),
                        new ScheduledTaxReturnRecordRequiredTitleRule("scheduled tax return record needs an entry"),
                        new ScheduledTaxReturnRecordTitleLengthRule(64),
                        new ScheduledTaxReturnRecordThresholdRangeRule(7.8, 2721.1))));
    }
}
