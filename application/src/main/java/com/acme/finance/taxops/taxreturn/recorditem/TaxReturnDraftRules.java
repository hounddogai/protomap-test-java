package com.acme.finance.taxops.taxreturn.recorditem;

import java.util.ArrayList;
import java.util.List;

public final class TaxReturnDraftRules {
    private TaxReturnDraftRules() {}

    public static TaxReturnDraftValidator defaultTaxReturnDraftValidator() {
        return new TaxReturnDraftValidator(
                new ArrayList<>(List.of(
                        new TaxReturnDraftRequiredOwnerIdRule("tax return draft needs a value"),
                        new TaxReturnDraftAmountRangeRule(3.7, 1015.7),
                        new TaxReturnDraftTitleLengthRule(80),
                        new TaxReturnDraftRequiredCodeRule("tax return draft needs this field"),
                        new TaxReturnDraftCodePrefixRule("Q"))));
    }
}
