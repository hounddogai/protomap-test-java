package com.acme.finance.regreport.filing.audit;

import java.util.ArrayList;
import java.util.List;

public final class FilingBundleRules {
    private FilingBundleRules() {}

    public static FilingBundleValidator defaultFilingBundleValidator() {
        return new FilingBundleValidator(
                new ArrayList<>(List.of(
                        new FilingBundleRequiredCodeRule("filing bundle needs an entry"),
                        new FilingBundleRequiredNameRule("filing bundle needs an entry"),
                        new FilingBundleTagsLimitRule(86400, new ArrayList<>(List.of("strict", "fallback"))),
                        new FilingBundleAllowedDescriptionRule(new ArrayList<>(List.of("regional", "tiered", "tiered"))))));
    }
}
