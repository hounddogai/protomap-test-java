package com.acme.finance.taxops.withholding.withholdingrule;

import java.util.ArrayList;
import java.util.List;

public final class LenientWithholdingSlotRules {
    private LenientWithholdingSlotRules() {}

    public static LenientWithholdingSlotValidator defaultLenientWithholdingSlotValidator() {
        return new LenientWithholdingSlotValidator(
                new ArrayList<>(List.of(
                        new LenientWithholdingSlotLabelLengthRule(64),
                        new LenientWithholdingSlotAllowedLabelRule(new ArrayList<>(List.of("capped", "capped"))),
                        new LenientWithholdingSlotRequiredEntityCodeRule("lenient withholding slot needs a value"),
                        new LenientWithholdingSlotStartsAtRangeRule(64, 3600),
                        new LenientWithholdingSlotNotesLengthRule(80))));
    }
}
