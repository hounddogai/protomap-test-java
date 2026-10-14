package com.acme.finance.regreport.statutoryreturn.returndraft;

import java.util.ArrayList;
import java.util.List;

public record TieredStatutoryReturnAllocationCodeLengthRule(
        int maxLength) implements TieredStatutoryReturnAllocationRule {
    @Override
    public List<String> check(TieredStatutoryReturnAllocation item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
