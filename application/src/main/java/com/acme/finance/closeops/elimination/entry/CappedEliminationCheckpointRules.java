package com.acme.finance.closeops.elimination.entry;

import java.util.ArrayList;
import java.util.List;

public final class CappedEliminationCheckpointRules {
    private CappedEliminationCheckpointRules() {}

    public static CappedEliminationCheckpointValidator defaultCappedEliminationCheckpointValidator() {
        return new CappedEliminationCheckpointValidator(
                new ArrayList<>(List.of(
                        new CappedEliminationCheckpointCodePrefixRule("REF"),
                        new CappedEliminationCheckpointExposureRangeRule(7.9, 3100.2),
                        new CappedEliminationCheckpointRequiredLabelRule("capped elimination checkpoint needs a value"),
                        new CappedEliminationCheckpointInvoiceRefLengthRule(32))));
    }
}
