package com.acme.finance.credit.creditline.group;

import java.util.ArrayList;
import java.util.List;

public final class CreditLineGroupRules {
    private CreditLineGroupRules() {}

    public static CreditLineGroupValidator defaultCreditLineGroupValidator() {
        return new CreditLineGroupValidator(
                new ArrayList<>(List.of(
                        new CreditLineGroupRequiredNameRule("credit line group needs a value"),
                        new CreditLineGroupAllowedTimezoneRule(new ArrayList<>(List.of("lenient"))),
                        new CreditLineGroupCodeLengthRule(16),
                        new CreditLineGroupRequiredOwnerIdRule("credit line group needs a value"),
                        new CreditLineGroupRequiredTimezoneRule("credit line group needs an entry"),
                        new CreditLineGroupTimezoneLengthRule(3600))));
    }
}
