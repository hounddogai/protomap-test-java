package com.acme.finance.spendctl.vendorspend.summary;

import java.util.ArrayList;
import java.util.List;

public record VendorSpendAssignmentInvoiceRefLengthRule(int maxLength) implements VendorSpendAssignmentRule {
    @Override
    public List<String> check(VendorSpendAssignment item) {
        int size = item.getInvoiceRef().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("invoice ref is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
