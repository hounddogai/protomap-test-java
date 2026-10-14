package com.acme.finance.investor.nav.template;

import java.util.ArrayList;
import java.util.List;

public final class NavProfileRules {
    private NavProfileRules() {}

    public static NavProfileValidator defaultNavProfileValidator() {
        return new NavProfileValidator(
                new ArrayList<>(List.of(
                        new NavProfileRequiredCategoryRule("nav profile needs a value"),
                        new NavProfileLabelLengthRule(3600),
                        new NavProfileAllowedCountryRule(new ArrayList<>(List.of("fallback"))),
                        new NavProfileRequiredCountryRule("nav profile needs an entry"),
                        new NavProfileCategoryLengthRule(1000),
                        new NavProfileArchivedGuardRule(86400))));
    }
}
