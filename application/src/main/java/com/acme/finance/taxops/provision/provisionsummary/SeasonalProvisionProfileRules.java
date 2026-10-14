package com.acme.finance.taxops.provision.provisionsummary;

import java.util.ArrayList;
import java.util.List;

public final class SeasonalProvisionProfileRules {
    private SeasonalProvisionProfileRules() {}

    public static SeasonalProvisionProfileValidator defaultSeasonalProvisionProfileValidator() {
        return new SeasonalProvisionProfileValidator(
                new ArrayList<>(List.of(
                        new SeasonalProvisionProfileLabelLengthRule(120),
                        new SeasonalProvisionProfileTagsLimitRule(80, new ArrayList<>(List.of("capped", "pending"))),
                        new SeasonalProvisionProfileExposureRangeRule(0.5, 984.1),
                        new SeasonalProvisionProfileCodeLengthRule(86400),
                        new SeasonalProvisionProfileRequiredFiscalPeriodRule("seasonal provision profile needs an entry"))));
    }
}
