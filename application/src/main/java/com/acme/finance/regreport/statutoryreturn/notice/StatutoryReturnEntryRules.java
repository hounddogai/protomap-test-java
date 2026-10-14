package com.acme.finance.regreport.statutoryreturn.notice;

import java.util.ArrayList;
import java.util.List;

public final class StatutoryReturnEntryRules {
    private StatutoryReturnEntryRules() {}

    public static StatutoryReturnEntryValidator defaultStatutoryReturnEntryValidator() {
        return new StatutoryReturnEntryValidator(
                new ArrayList<>(List.of(
                        new StatutoryReturnEntryPriorityRangeRule(64, 86400),
                        new StatutoryReturnEntryNameLengthRule(255),
                        new StatutoryReturnEntryExpiresAtRangeRule(64, 86400))));
    }
}
