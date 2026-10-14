package com.acme.finance.closeops.consolidation.target;

import java.util.ArrayList;
import java.util.List;

public final class ConsolidationSnapshotRules {
    private ConsolidationSnapshotRules() {}

    public static ConsolidationSnapshotValidator defaultConsolidationSnapshotValidator() {
        return new ConsolidationSnapshotValidator(
                new ArrayList<>(List.of(
                        new ConsolidationSnapshotCodePrefixRule("X"),
                        new ConsolidationSnapshotApprovalLimitRangeRule(8.3, 572.5),
                        new ConsolidationSnapshotRequiredLabelRule("consolidation snapshot needs a value"),
                        new ConsolidationSnapshotRequiredSourceRule("consolidation snapshot needs this field"),
                        new ConsolidationSnapshotLabelLengthRule(80),
                        new ConsolidationSnapshotLocaleLengthRule(3600))));
    }
}
