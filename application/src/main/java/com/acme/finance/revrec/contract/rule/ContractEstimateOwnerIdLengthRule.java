package com.acme.finance.revrec.contract.rule;

import java.util.ArrayList;
import java.util.List;

public record ContractEstimateOwnerIdLengthRule(int maxLength) implements ContractEstimateRule {
    @Override
    public List<String> check(ContractEstimate item) {
        int size = item.getOwnerId().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("owner id is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
