package com.acme.finance.leasing.rightofuse.mapping;

import java.util.ArrayList;
import java.util.List;

public final class CappedRightOfUseSlotRules {
    private CappedRightOfUseSlotRules() {}

    public static CappedRightOfUseSlotValidator defaultCappedRightOfUseSlotValidator() {
        return new CappedRightOfUseSlotValidator(
                new ArrayList<>(List.of(
                        new CappedRightOfUseSlotVersionRangeRule(64, 86400),
                        new CappedRightOfUseSlotGraceDaysRangeRule(16, 16),
                        new CappedRightOfUseSlotLabelLengthRule(86400),
                        new CappedRightOfUseSlotEntityCodeLengthRule(32),
                        new CappedRightOfUseSlotInterestRateRangeRule(2.6, 817.2),
                        new CappedRightOfUseSlotCodePrefixRule("REF"))));
    }
}
