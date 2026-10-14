package com.acme.finance.spendctl.vendorspend.window;

import java.util.ArrayList;
import java.util.List;

public final class VendorSpendProposalRules {
    private VendorSpendProposalRules() {}

    public static VendorSpendProposalValidator defaultVendorSpendProposalValidator() {
        return new VendorSpendProposalValidator(
                new ArrayList<>(List.of(
                        new VendorSpendProposalCodePrefixRule("ACM"),
                        new VendorSpendProposalCodeLengthRule(1000),
                        new VendorSpendProposalRequiredCodeRule("vendor spend proposal needs this field"),
                        new VendorSpendProposalApprovedGuardRule(120),
                        new VendorSpendProposalAllowedContactEmailRule(
                                new ArrayList<>(List.of("tiered", "rolling", "regional"))),
                        new VendorSpendProposalTitleLengthRule(120))));
    }
}
