package com.acme.finance.revrec.contract.rule;

import java.util.ArrayList;
import java.util.List;

public record ContractRuleEntityCodeLengthRule(int maxLength) implements ContractRuleRule {
    @Override
    public List<String> check(ContractRule item) {
        int size = item.getEntityCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("entity code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
