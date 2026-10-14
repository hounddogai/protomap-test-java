package com.acme.finance.spendctl.vendorspend.spendmilestone;

import java.util.ArrayList;
import java.util.List;

public record DefaultVendorSpendGroupRequiredInvoiceRefRule(String message) implements DefaultVendorSpendGroupRule {
    @Override
    public List<String> check(DefaultVendorSpendGroup item) {
        if ("".equals(item.getInvoiceRef().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
