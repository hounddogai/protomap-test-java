package com.acme.finance.fpna.allocation.variance;

import java.util.ArrayList;
import java.util.List;

public record WeightedAllocationLedgerContactEmailLengthRule(int maxLength) implements WeightedAllocationLedgerRule {
    @Override
    public List<String> check(WeightedAllocationLedger item) {
        int size = item.getContactEmail().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("contact email is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
