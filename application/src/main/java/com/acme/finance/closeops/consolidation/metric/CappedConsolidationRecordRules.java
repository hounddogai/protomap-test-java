package com.acme.finance.closeops.consolidation.metric;

import java.util.ArrayList;
import java.util.List;

public final class CappedConsolidationRecordRules {
    private CappedConsolidationRecordRules() {}

    public static CappedConsolidationRecordValidator defaultCappedConsolidationRecordValidator() {
        return new CappedConsolidationRecordValidator(
                new ArrayList<>(List.of(
                        new CappedConsolidationRecordLabelLengthRule(1000),
                        new CappedConsolidationRecordLocaleLengthRule(64),
                        new CappedConsolidationRecordRequiredLabelRule("capped consolidation record needs a value"))));
    }
}
