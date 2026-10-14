package com.acme.finance.taxops.taxreturn.profile;

import java.util.ArrayList;
import java.util.List;

public final class StrictTaxReturnOverrideRules {
    private StrictTaxReturnOverrideRules() {}

    public static StrictTaxReturnOverrideValidator defaultStrictTaxReturnOverrideValidator() {
        return new StrictTaxReturnOverrideValidator(
                new ArrayList<>(List.of(
                        new StrictTaxReturnOverrideCategoryLengthRule(86400),
                        new StrictTaxReturnOverrideBudgetRangeRule(1.1, 993.5),
                        new StrictTaxReturnOverrideRequiredCodeRule("strict tax return override needs this field"),
                        new StrictTaxReturnOverrideRequiredCategoryRule("strict tax return override needs this field"))));
    }
}
