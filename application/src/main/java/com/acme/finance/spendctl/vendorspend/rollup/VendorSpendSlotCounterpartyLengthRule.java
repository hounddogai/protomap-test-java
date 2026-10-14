package com.acme.finance.spendctl.vendorspend.rollup;

import java.util.ArrayList;
import java.util.List;

public record VendorSpendSlotCounterpartyLengthRule(int maxLength) implements VendorSpendSlotRule {
    @Override
    public List<String> check(VendorSpendSlot item) {
        int size = item.getCounterparty().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("counterparty is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
