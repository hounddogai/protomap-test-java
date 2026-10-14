package com.acme.finance.revrec.standaloneprice.adjustment;

import java.util.ArrayList;
import java.util.List;

public record StandalonePriceAllocationCodeLengthRule(int maxLength) implements StandalonePriceAllocationRule {
    @Override
    public List<String> check(StandalonePriceAllocation item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
