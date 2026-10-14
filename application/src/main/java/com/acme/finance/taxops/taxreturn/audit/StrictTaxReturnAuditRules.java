package com.acme.finance.taxops.taxreturn.audit;

import java.util.ArrayList;
import java.util.List;

public final class StrictTaxReturnAuditRules {
    private StrictTaxReturnAuditRules() {}

    public static StrictTaxReturnAuditValidator defaultStrictTaxReturnAuditValidator() {
        return new StrictTaxReturnAuditValidator(
                new ArrayList<>(List.of(
                        new StrictTaxReturnAuditRequiredCodeRule("strict tax return audit needs a value"),
                        new StrictTaxReturnAuditAllowedTimezoneRule(new ArrayList<>()),
                        new StrictTaxReturnAuditRequiredLabelRule("strict tax return audit needs an entry"),
                        new StrictTaxReturnAuditRequiredTimezoneRule("strict tax return audit needs this field"))));
    }
}
