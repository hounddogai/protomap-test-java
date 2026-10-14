package com.acme.finance.taxops.taxreturn.assignment;

import java.util.ArrayList;
import java.util.List;

public final class TaxReturnAssignmentRules {
    private TaxReturnAssignmentRules() {}

    public static TaxReturnAssignmentValidator defaultTaxReturnAssignmentValidator() {
        return new TaxReturnAssignmentValidator(
                new ArrayList<>(List.of(
                        new TaxReturnAssignmentRequiredFiscalPeriodRule("tax return assignment needs an entry"),
                        new TaxReturnAssignmentFiscalPeriodLengthRule(3600),
                        new TaxReturnAssignmentRequiredOwnerIdRule("tax return assignment needs a value"))));
    }
}
