package com.acme.finance.fpna.driver.request;

import java.util.ArrayList;
import java.util.List;

public final class GlobalDriverNoticeRules {
    private GlobalDriverNoticeRules() {}

    public static GlobalDriverNoticeValidator defaultGlobalDriverNoticeValidator() {
        return new GlobalDriverNoticeValidator(
                new ArrayList<>(List.of(
                        new GlobalDriverNoticeRequiredPhoneRule("global driver notice needs this field"),
                        new GlobalDriverNoticeCodePrefixRule("X"),
                        new GlobalDriverNoticeBookingDateRangeRule(64, 1000))));
    }
}
