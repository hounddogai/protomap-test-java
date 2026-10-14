package com.acme.finance.revrec.contract.score;

import java.util.ArrayList;
import java.util.List;

public record GlobalContractSummaryRequiredCodeRule(String message) implements GlobalContractSummaryRule {
    @Override
    public List<String> check(GlobalContractSummary item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
