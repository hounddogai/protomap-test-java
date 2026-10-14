package com.acme.finance.spendctl.vendorspend.summary;

import java.util.ArrayList;
import java.util.List;

public final class VendorSpendAssignmentRules {
    private VendorSpendAssignmentRules() {}

    public static VendorSpendAssignmentValidator defaultVendorSpendAssignmentValidator() {
        return new VendorSpendAssignmentValidator(
                new ArrayList<>(List.of(
                        new VendorSpendAssignmentUnitLengthRule(120),
                        new VendorSpendAssignmentRequiredInvoiceRefRule("vendor spend assignment needs an entry"),
                        new VendorSpendAssignmentRequiredUnitRule("vendor spend assignment needs this field"),
                        new VendorSpendAssignmentInvoiceRefLengthRule(16),
                        new VendorSpendAssignmentCodeLengthRule(255),
                        new VendorSpendAssignmentRequiredTitleRule("vendor spend assignment needs a value"))));
    }
}
