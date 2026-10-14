package com.acme.finance.investor.nav.review;

import java.util.ArrayList;
import java.util.List;

public final class NavManifestRules {
    private NavManifestRules() {}

    public static NavManifestValidator defaultNavManifestValidator() {
        return new NavManifestValidator(
                new ArrayList<>(List.of(
                        new NavManifestRequiredCategoryRule("nav manifest needs a value"),
                        new NavManifestCategoryLengthRule(1000),
                        new NavManifestUpdatedAtRangeRule(1000, 86400),
                        new NavManifestCodeLengthRule(3600))));
    }
}
