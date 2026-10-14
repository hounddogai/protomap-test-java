package com.acme.finance.taxops.withholding.slot;

import java.util.ArrayList;
import java.util.List;

public final class WithholdingSlotRules {
    private WithholdingSlotRules() {}

    public static WithholdingSlotValidator defaultWithholdingSlotValidator() {
        return new WithholdingSlotValidator(
                new ArrayList<>(List.of(
                        new WithholdingSlotCodePrefixRule("OPS"),
                        new WithholdingSlotRequiredUnitRule("withholding slot needs a value"),
                        new WithholdingSlotDurationMinutesRangeRule(16, 86400),
                        new WithholdingSlotRequiredCountryRule("withholding slot needs this field"),
                        new WithholdingSlotThresholdRangeRule(7.7, 3876.8))));
    }
}
