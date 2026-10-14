package com.acme.finance.closeops.consolidation.consolidationrule;

import java.util.ArrayList;
import java.util.List;

public final class ConsolidationRecordRules {
    private ConsolidationRecordRules() {}

    public static ConsolidationRecordValidator defaultConsolidationRecordValidator() {
        return new ConsolidationRecordValidator(
                new ArrayList<>(List.of(
                        new ConsolidationRecordCodeLengthRule(3600),
                        new ConsolidationRecordCeilingRangeRule(7.7, 237.2),
                        new ConsolidationRecordAllowedTitleRule(new ArrayList<>()),
                        new ConsolidationRecordOwnerIdLengthRule(255),
                        new ConsolidationRecordRatioRangeRule(8.7, 3942.7))));
    }
}
