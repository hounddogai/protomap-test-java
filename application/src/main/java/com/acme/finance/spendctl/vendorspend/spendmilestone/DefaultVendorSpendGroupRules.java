package com.acme.finance.spendctl.vendorspend.spendmilestone;

import java.util.ArrayList;
import java.util.List;

public final class DefaultVendorSpendGroupRules {
    private DefaultVendorSpendGroupRules() {}

    public static DefaultVendorSpendGroupValidator defaultDefaultVendorSpendGroupValidator() {
        return new DefaultVendorSpendGroupValidator(
                new ArrayList<>(List.of(
                        new DefaultVendorSpendGroupCodePrefixRule("Q"),
                        new DefaultVendorSpendGroupSegmentLengthRule(80),
                        new DefaultVendorSpendGroupRequiredInvoiceRefRule("default vendor spend group needs an entry"),
                        new DefaultVendorSpendGroupRequiredSegmentRule("default vendor spend group needs an entry"))));
    }
}
