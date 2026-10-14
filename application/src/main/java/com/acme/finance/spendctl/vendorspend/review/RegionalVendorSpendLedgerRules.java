package com.acme.finance.spendctl.vendorspend.review;

import java.util.ArrayList;
import java.util.List;

public final class RegionalVendorSpendLedgerRules {
    private RegionalVendorSpendLedgerRules() {}

    public static RegionalVendorSpendLedgerValidator defaultRegionalVendorSpendLedgerValidator() {
        return new RegionalVendorSpendLedgerValidator(
                new ArrayList<>(List.of(
                        new RegionalVendorSpendLedgerInterestRateRangeRule(4.1, 2309.5),
                        new RegionalVendorSpendLedgerFloorValueRangeRule(0.1, 1426.0),
                        new RegionalVendorSpendLedgerRequiredTimezoneRule("regional vendor spend ledger needs a value"),
                        new RegionalVendorSpendLedgerAllowedNameRule(new ArrayList<>(List.of("pending"))),
                        new RegionalVendorSpendLedgerRequiredNameRule("regional vendor spend ledger needs this field"),
                        new RegionalVendorSpendLedgerCodePrefixRule("Q"))));
    }
}
