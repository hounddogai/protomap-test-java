package com.acme.finance.taxops.taxreturn.returngroup;

import java.util.ArrayList;
import java.util.List;

public final class RegionalTaxReturnProfileRules {
    private RegionalTaxReturnProfileRules() {}

    public static RegionalTaxReturnProfileValidator defaultRegionalTaxReturnProfileValidator() {
        return new RegionalTaxReturnProfileValidator(
                new ArrayList<>(List.of(
                        new RegionalTaxReturnProfileAllowedChannelRule(
                                new ArrayList<>(List.of("manual", "fallback", "pending"))),
                        new RegionalTaxReturnProfileWeightRangeRule(6.0, 2264.3),
                        new RegionalTaxReturnProfilePrincipalRangeRule(4.6, 3655.2),
                        new RegionalTaxReturnProfileCodeLengthRule(32),
                        new RegionalTaxReturnProfileTimezoneLengthRule(80),
                        new RegionalTaxReturnProfileTitleLengthRule(80))));
    }
}
