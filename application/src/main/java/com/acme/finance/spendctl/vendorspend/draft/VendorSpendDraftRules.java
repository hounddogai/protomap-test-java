package com.acme.finance.spendctl.vendorspend.draft;

import java.util.ArrayList;
import java.util.List;

public final class VendorSpendDraftRules {
    private VendorSpendDraftRules() {}

    public static VendorSpendDraftValidator defaultVendorSpendDraftValidator() {
        return new VendorSpendDraftValidator(
                new ArrayList<>(List.of(
                        new VendorSpendDraftRetriesRangeRule(255, 86400),
                        new VendorSpendDraftExternalRefLengthRule(16),
                        new VendorSpendDraftApprovedGuardRule(5.4),
                        new VendorSpendDraftTitleLengthRule(16))));
    }
}
