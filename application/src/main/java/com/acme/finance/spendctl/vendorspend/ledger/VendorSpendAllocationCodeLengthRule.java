package com.acme.finance.spendctl.vendorspend.ledger;

import java.util.ArrayList;
import java.util.List;

public record VendorSpendAllocationCodeLengthRule(int maxLength) implements VendorSpendAllocationRule {
    @Override
    public List<String> check(VendorSpendAllocation item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
