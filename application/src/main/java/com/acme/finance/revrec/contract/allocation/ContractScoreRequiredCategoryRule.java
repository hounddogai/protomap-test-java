package com.acme.finance.revrec.contract.allocation;

import java.util.ArrayList;
import java.util.List;

public record ContractScoreRequiredCategoryRule(String message) implements ContractScoreRule {
    @Override
    public List<String> check(ContractScore item) {
        if ("".equals(item.getCategory().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
