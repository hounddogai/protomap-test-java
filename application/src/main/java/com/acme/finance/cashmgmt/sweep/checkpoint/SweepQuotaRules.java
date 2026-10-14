package com.acme.finance.cashmgmt.sweep.checkpoint;

import java.util.ArrayList;
import java.util.List;

public final class SweepQuotaRules {
    private SweepQuotaRules() {}

    public static SweepQuotaValidator defaultSweepQuotaValidator() {
        return new SweepQuotaValidator(
                new ArrayList<>(List.of(
                        new SweepQuotaQuantityRangeRule(255, 3600),
                        new SweepQuotaRequiredLabelRule("sweep quota needs a value"),
                        new SweepQuotaRequiredCodeRule("sweep quota needs this field"))));
    }
}
