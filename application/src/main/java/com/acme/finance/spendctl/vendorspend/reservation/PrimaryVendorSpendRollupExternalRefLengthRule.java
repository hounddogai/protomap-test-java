package com.acme.finance.spendctl.vendorspend.reservation;

import java.util.ArrayList;
import java.util.List;

public record PrimaryVendorSpendRollupExternalRefLengthRule(int maxLength) implements PrimaryVendorSpendRollupRule {
    @Override
    public List<String> check(PrimaryVendorSpendRollup item) {
        int size = item.getExternalRef().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("external ref is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
