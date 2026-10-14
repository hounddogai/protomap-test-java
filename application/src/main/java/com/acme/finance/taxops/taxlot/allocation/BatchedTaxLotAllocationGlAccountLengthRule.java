package com.acme.finance.taxops.taxlot.allocation;

import java.util.ArrayList;
import java.util.List;

public record BatchedTaxLotAllocationGlAccountLengthRule(int maxLength) implements BatchedTaxLotAllocationRule {
    @Override
    public List<String> check(BatchedTaxLotAllocation item) {
        int size = item.getGlAccount().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("gl account is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
