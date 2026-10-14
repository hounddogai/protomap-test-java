package com.acme.finance.taxops.taxlot.cycle;

import java.util.ArrayList;
import java.util.List;

public final class PendingTaxLotCycleRules {
    private PendingTaxLotCycleRules() {}

    public static PendingTaxLotCycleValidator defaultPendingTaxLotCycleValidator() {
        return new PendingTaxLotCycleValidator(
                new ArrayList<>(List.of(
                        new PendingTaxLotCycleDescriptionLengthRule(16),
                        new PendingTaxLotCycleGlAccountLengthRule(3600),
                        new PendingTaxLotCycleCodePrefixRule("OPS"),
                        new PendingTaxLotCyclePinnedGuardRule(16),
                        new PendingTaxLotCycleQuantityRangeRule(32, 255),
                        new PendingTaxLotCycleRequiredCodeRule("pending tax lot cycle needs an entry"))));
    }
}
