package com.acme.finance.taxops.withholding.adjustment;

import java.util.ArrayList;
import java.util.List;

public final class WeightedWithholdingSlotRules {
    private WeightedWithholdingSlotRules() {}

    public static WeightedWithholdingSlotValidator defaultWeightedWithholdingSlotValidator() {
        return new WeightedWithholdingSlotValidator(
                new ArrayList<>(List.of(
                        new WeightedWithholdingSlotCodeLengthRule(255),
                        new WeightedWithholdingSlotNameLengthRule(120),
                        new WeightedWithholdingSlotExpiresAtRangeRule(64, 1000))));
    }
}
