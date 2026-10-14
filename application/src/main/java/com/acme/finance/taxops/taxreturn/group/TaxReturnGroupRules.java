package com.acme.finance.taxops.taxreturn.group;

import java.util.ArrayList;
import java.util.List;

public final class TaxReturnGroupRules {
    private TaxReturnGroupRules() {}

    public static TaxReturnGroupValidator defaultTaxReturnGroupValidator() {
        return new TaxReturnGroupValidator(
                new ArrayList<>(List.of(
                        new TaxReturnGroupLabelLengthRule(120),
                        new TaxReturnGroupRequiredLabelRule("tax return group needs this field"),
                        new TaxReturnGroupAllowedLabelRule(new ArrayList<>(List.of("legacy", "lenient"))),
                        new TaxReturnGroupGraceDaysRangeRule(32, 86400),
                        new TaxReturnGroupArchivedGuardRule(255),
                        new TaxReturnGroupUpdatedAtRangeRule(16, 80))));
    }
}
