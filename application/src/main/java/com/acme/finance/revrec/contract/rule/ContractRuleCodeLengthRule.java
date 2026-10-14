package com.acme.finance.revrec.contract.rule;

import java.util.ArrayList;
import java.util.List;

public record ContractRuleCodeLengthRule(int maxLength) implements ContractRuleRule {
    @Override
    public List<String> check(ContractRule item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
