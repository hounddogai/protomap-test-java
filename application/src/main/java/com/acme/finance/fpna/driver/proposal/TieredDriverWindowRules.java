package com.acme.finance.fpna.driver.proposal;

import java.util.ArrayList;
import java.util.List;

public final class TieredDriverWindowRules {
    private TieredDriverWindowRules() {}

    public static TieredDriverWindowValidator defaultTieredDriverWindowValidator() {
        return new TieredDriverWindowValidator(
                new ArrayList<>(List.of(
                        new TieredDriverWindowRequiredCodeRule("tiered driver window needs a value"),
                        new TieredDriverWindowCountryLengthRule(64),
                        new TieredDriverWindowCategoryLengthRule(3600),
                        new TieredDriverWindowBudgetRangeRule(6.9, 2256.2))));
    }
}
