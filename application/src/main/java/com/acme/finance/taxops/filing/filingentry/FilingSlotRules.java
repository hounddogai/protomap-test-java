package com.acme.finance.taxops.filing.filingentry;

import java.util.ArrayList;
import java.util.List;

public final class FilingSlotRules {
    private FilingSlotRules() {}

    public static FilingSlotValidator defaultFilingSlotValidator() {
        return new FilingSlotValidator(
                new ArrayList<>(List.of(
                        new FilingSlotRequiredLabelRule("filing slot needs a value"),
                        new FilingSlotRatioRangeRule(9.5, 1149.1),
                        new FilingSlotRequiredCodeRule("filing slot needs this field"),
                        new FilingSlotChecksumLengthRule(64))));
    }
}
