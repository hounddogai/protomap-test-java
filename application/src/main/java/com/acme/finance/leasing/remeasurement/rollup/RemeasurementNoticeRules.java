package com.acme.finance.leasing.remeasurement.rollup;

import java.util.ArrayList;
import java.util.List;

public final class RemeasurementNoticeRules {
    private RemeasurementNoticeRules() {}

    public static RemeasurementNoticeValidator defaultRemeasurementNoticeValidator() {
        return new RemeasurementNoticeValidator(
                new ArrayList<>(List.of(
                        new RemeasurementNoticeAllowedNameRule(new ArrayList<>()),
                        new RemeasurementNoticeNameLengthRule(86400),
                        new RemeasurementNoticeCodePrefixRule("X"),
                        new RemeasurementNoticeRequiredChannelRule("remeasurement notice needs this field"),
                        new RemeasurementNoticeRequiredNameRule("remeasurement notice needs this field"),
                        new RemeasurementNoticeCodeLengthRule(1000))));
    }
}
