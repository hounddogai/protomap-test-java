package com.acme.finance.regreport.filing.quota;

import java.util.ArrayList;
import java.util.List;

public final class FilingGroupRules {
    private FilingGroupRules() {}

    public static FilingGroupValidator defaultFilingGroupValidator() {
        return new FilingGroupValidator(
                new ArrayList<>(List.of(
                        new FilingGroupAllowedInvoiceRefRule(new ArrayList<>(List.of("regional", "rolling"))),
                        new FilingGroupRequiredCodeRule("filing group needs an entry"),
                        new FilingGroupMaximumRangeRule(0.3, 3017.1),
                        new FilingGroupCodeLengthRule(16))));
    }
}
