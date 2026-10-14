package com.acme.finance.revrec.contract.rollup;

import java.util.ArrayList;
import java.util.List;

public record ContractRollupCodeLengthRule(int maxLength) implements ContractRollupRule {
    @Override
    public List<String> check(ContractRollup item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
