package com.acme.finance.revrec.contract.baseline;

import java.util.ArrayList;
import java.util.List;

public record FallbackContractExceptionUnitLengthRule(int maxLength) implements FallbackContractExceptionRule {
    @Override
    public List<String> check(FallbackContractException item) {
        int size = item.getUnit().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("unit is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
