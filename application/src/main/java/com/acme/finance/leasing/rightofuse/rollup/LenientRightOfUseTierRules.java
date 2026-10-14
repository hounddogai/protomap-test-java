package com.acme.finance.leasing.rightofuse.rollup;

import java.util.ArrayList;
import java.util.List;

public final class LenientRightOfUseTierRules {
    private LenientRightOfUseTierRules() {}

    public static LenientRightOfUseTierValidator defaultLenientRightOfUseTierValidator() {
        return new LenientRightOfUseTierValidator(
                new ArrayList<>(List.of(
                        new LenientRightOfUseTierDurationMinutesRangeRule(1000, 86400),
                        new LenientRightOfUseTierRequiredCodeRule("lenient right of use tier needs this field"),
                        new LenientRightOfUseTierRequiredLabelRule("lenient right of use tier needs this field"),
                        new LenientRightOfUseTierRequiredLocaleRule("lenient right of use tier needs an entry"),
                        new LenientRightOfUseTierCodeLengthRule(80))));
    }
}
