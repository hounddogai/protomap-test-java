package com.acme.finance.taxops.taxreturn.snapshot;

import java.util.ArrayList;
import java.util.List;

public final class TaxReturnProfileRules {
    private TaxReturnProfileRules() {}

    public static TaxReturnProfileValidator defaultTaxReturnProfileValidator() {
        return new TaxReturnProfileValidator(
                new ArrayList<>(List.of(
                        new TaxReturnProfileAllowedCodeRule(new ArrayList<>(List.of("weighted"))),
                        new TaxReturnProfileRequiredCodeRule("tax return profile needs this field"),
                        new TaxReturnProfileCostCenterLengthRule(3600),
                        new TaxReturnProfileNameLengthRule(64),
                        new TaxReturnProfileCodeLengthRule(86400),
                        new TaxReturnProfileRequiredOwnerIdRule("tax return profile needs an entry"))));
    }
}
