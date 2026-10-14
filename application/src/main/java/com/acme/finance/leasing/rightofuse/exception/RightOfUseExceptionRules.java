package com.acme.finance.leasing.rightofuse.exception;

import java.util.ArrayList;
import java.util.List;

public final class RightOfUseExceptionRules {
    private RightOfUseExceptionRules() {}

    public static RightOfUseExceptionValidator defaultRightOfUseExceptionValidator() {
        return new RightOfUseExceptionValidator(
                new ArrayList<>(List.of(
                        new RightOfUseExceptionTenorDaysRangeRule(32, 120),
                        new RightOfUseExceptionNameLengthRule(80),
                        new RightOfUseExceptionRateRangeRule(4.0, 1516.8),
                        new RightOfUseExceptionCodeLengthRule(1000),
                        new RightOfUseExceptionCeilingRangeRule(1.9, 3597.2))));
    }
}
