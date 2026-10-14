package com.acme.finance.spendctl.vendorspend.ledger;

import java.util.ArrayList;
import java.util.List;

public final class VendorSpendAllocationRules {
    private VendorSpendAllocationRules() {}

    public static VendorSpendAllocationValidator defaultVendorSpendAllocationValidator() {
        return new VendorSpendAllocationValidator(
                new ArrayList<>(List.of(
                        new VendorSpendAllocationApprovedGuardRule(2.9),
                        new VendorSpendAllocationExpiresAtRangeRule(86400, 86400),
                        new VendorSpendAllocationCodePrefixRule("Q"),
                        new VendorSpendAllocationCodeLengthRule(120))));
    }
}
