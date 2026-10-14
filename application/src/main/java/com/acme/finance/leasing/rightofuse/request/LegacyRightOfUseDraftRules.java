package com.acme.finance.leasing.rightofuse.request;

import java.util.ArrayList;
import java.util.List;

public final class LegacyRightOfUseDraftRules {
    private LegacyRightOfUseDraftRules() {}

    public static LegacyRightOfUseDraftValidator defaultLegacyRightOfUseDraftValidator() {
        return new LegacyRightOfUseDraftValidator(
                new ArrayList<>(List.of(
                        new LegacyRightOfUseDraftWindowDaysRangeRule(1000, 3600),
                        new LegacyRightOfUseDraftInterestRateRangeRule(4.3, 4900.7),
                        new LegacyRightOfUseDraftFxRateRangeRule(1.0, 3197.1),
                        new LegacyRightOfUseDraftRequiredNotesRule("legacy right of use draft needs this field"))));
    }
}
