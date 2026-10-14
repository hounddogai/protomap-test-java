package com.acme.finance.revrec.contract.forecast;

import java.util.ArrayList;
import java.util.List;

public record ContractMilestoneCodeLengthRule(int maxLength) implements ContractMilestoneRule {
    @Override
    public List<String> check(ContractMilestone item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
