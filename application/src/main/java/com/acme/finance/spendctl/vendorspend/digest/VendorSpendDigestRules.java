package com.acme.finance.spendctl.vendorspend.digest;

import java.util.ArrayList;
import java.util.List;

public final class VendorSpendDigestRules {
    private VendorSpendDigestRules() {}

    public static VendorSpendDigestValidator defaultVendorSpendDigestValidator() {
        return new VendorSpendDigestValidator(
                new ArrayList<>(List.of(
                        new VendorSpendDigestLabelLengthRule(3600),
                        new VendorSpendDigestCodePrefixRule("Q"),
                        new VendorSpendDigestRequiredCounterpartyRule("vendor spend digest needs a value"))));
    }
}
