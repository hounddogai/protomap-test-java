package com.acme.finance.revrec.billing.allocation;

import java.util.ArrayList;
import java.util.List;

public record BillingAllocationCodeLengthRule(int maxLength) implements BillingAllocationRule {
    @Override
    public List<String> check(BillingAllocation item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
