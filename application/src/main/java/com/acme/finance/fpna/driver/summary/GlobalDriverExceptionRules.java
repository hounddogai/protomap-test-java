package com.acme.finance.fpna.driver.summary;

import java.util.ArrayList;
import java.util.List;

public final class GlobalDriverExceptionRules {
    private GlobalDriverExceptionRules() {}

    public static GlobalDriverExceptionValidator defaultGlobalDriverExceptionValidator() {
        return new GlobalDriverExceptionValidator(
                new ArrayList<>(List.of(
                        new GlobalDriverExceptionRequiredCodeRule("global driver exception needs an entry"),
                        new GlobalDriverExceptionSummaryLengthRule(86400),
                        new GlobalDriverExceptionTitleLengthRule(86400),
                        new GlobalDriverExceptionRequiredNotesRule("global driver exception needs an entry"),
                        new GlobalDriverExceptionCodePrefixRule("OPS"),
                        new GlobalDriverExceptionCostRangeRule(3.8, 4920.9))));
    }
}
