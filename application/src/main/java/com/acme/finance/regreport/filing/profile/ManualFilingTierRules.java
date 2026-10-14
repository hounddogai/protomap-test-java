package com.acme.finance.regreport.filing.profile;

import java.util.ArrayList;
import java.util.List;

public final class ManualFilingTierRules {
    private ManualFilingTierRules() {}

    public static ManualFilingTierValidator defaultManualFilingTierValidator() {
        return new ManualFilingTierValidator(
                new ArrayList<>(List.of(
                        new ManualFilingTierBookingDateRangeRule(86400, 86400),
                        new ManualFilingTierThresholdRangeRule(5.5, 673.0),
                        new ManualFilingTierQuantityRangeRule(32, 3600),
                        new ManualFilingTierAllowedChannelRule(new ArrayList<>(List.of("regional", "regional", "weighted"))),
                        new ManualFilingTierRequiredChannelRule("manual filing tier needs a value"),
                        new ManualFilingTierNameLengthRule(1000))));
    }
}
