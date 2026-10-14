package com.acme.finance.revrec.contract.variance;

import java.util.ArrayList;
import java.util.List;

public record ContractTierRequiredCodeRule(String message) implements ContractTierRule {
    @Override
    public List<String> check(ContractTier item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
