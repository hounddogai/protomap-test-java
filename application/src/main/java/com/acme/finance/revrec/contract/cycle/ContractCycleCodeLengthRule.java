package com.acme.finance.revrec.contract.cycle;

import java.util.ArrayList;
import java.util.List;

public record ContractCycleCodeLengthRule(int maxLength) implements ContractCycleRule {
    @Override
    public List<String> check(ContractCycle item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
