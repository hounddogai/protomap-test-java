package com.acme.finance.fpna.driver.overrideitem;

import java.util.ArrayList;
import java.util.List;

public final class DriverNoticeRules {
    private DriverNoticeRules() {}

    public static DriverNoticeValidator defaultDriverNoticeValidator() {
        return new DriverNoticeValidator(
                new ArrayList<>(List.of(
                        new DriverNoticeCodeLengthRule(16),
                        new DriverNoticeValueDateRangeRule(64, 255),
                        new DriverNoticeRequiredLabelRule("driver notice needs this field"))));
    }
}
