package com.acme.finance.revrec.standaloneprice.window;

import java.util.ArrayList;
import java.util.List;

public final class AdaptiveStandalonePriceWindowRules {
    private AdaptiveStandalonePriceWindowRules() {}

    public static AdaptiveStandalonePriceWindowValidator defaultAdaptiveStandalonePriceWindowValidator() {
        return new AdaptiveStandalonePriceWindowValidator(
                new ArrayList<>(List.of(
                        new AdaptiveStandalonePriceWindowContactEmailLengthRule(86400),
                        new AdaptiveStandalonePriceWindowRequiredTitleRule("adaptive standalone price window needs an entry"),
                        new AdaptiveStandalonePriceWindowTagsLimitRule(80, new ArrayList<>()),
                        new AdaptiveStandalonePriceWindowAllowedTitleRule(new ArrayList<>(List.of("strict", "global"))),
                        new AdaptiveStandalonePriceWindowPrincipalRangeRule(6.4, 63.4))));
    }
}
