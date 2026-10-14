package com.acme.finance.leasing.rightofuse.exception;

import java.util.ArrayList;
import java.util.List;

public final class LenientRightOfUseSlotRules {
    private LenientRightOfUseSlotRules() {}

    public static LenientRightOfUseSlotValidator defaultLenientRightOfUseSlotValidator() {
        return new LenientRightOfUseSlotValidator(
                new ArrayList<>(List.of(
                        new LenientRightOfUseSlotTitleLengthRule(16),
                        new LenientRightOfUseSlotCodePrefixRule("REF"),
                        new LenientRightOfUseSlotRequiredTitleRule("lenient right of use slot needs a value"),
                        new LenientRightOfUseSlotVersionRangeRule(3600, 3600),
                        new LenientRightOfUseSlotCeilingRangeRule(8.0, 2634.9))));
    }
}
