package com.acme.finance.leasing.rightofuse.draft;

import java.util.ArrayList;
import java.util.List;

public final class RightOfUseDraftRules {
    private RightOfUseDraftRules() {}

    public static RightOfUseDraftValidator defaultRightOfUseDraftValidator() {
        return new RightOfUseDraftValidator(
                new ArrayList<>(List.of(
                        new RightOfUseDraftCategoryLengthRule(3600),
                        new RightOfUseDraftRequiredInvoiceRefRule("right of use draft needs this field"),
                        new RightOfUseDraftWindowDaysRangeRule(16, 3600))));
    }
}
