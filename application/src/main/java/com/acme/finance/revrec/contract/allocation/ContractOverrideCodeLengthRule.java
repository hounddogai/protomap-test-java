package com.acme.finance.revrec.contract.allocation;

import java.util.ArrayList;
import java.util.List;

public record ContractOverrideCodeLengthRule(int maxLength) implements ContractOverrideRule {
    @Override
    public List<String> check(ContractOverride item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
