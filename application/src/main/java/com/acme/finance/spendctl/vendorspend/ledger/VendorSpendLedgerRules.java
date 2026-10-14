package com.acme.finance.spendctl.vendorspend.ledger;

import java.util.ArrayList;
import java.util.List;

public final class VendorSpendLedgerRules {
    private VendorSpendLedgerRules() {}

    public static VendorSpendLedgerValidator defaultVendorSpendLedgerValidator() {
        return new VendorSpendLedgerValidator(
                new ArrayList<>(List.of(
                        new VendorSpendLedgerPriorityRangeRule(16, 1000),
                        new VendorSpendLedgerCodePrefixRule("OPS"),
                        new VendorSpendLedgerPrincipalRangeRule(3.7, 1636.2))));
    }
}
