package com.acme.finance.revrec.contract.rollup;

import java.util.ArrayList;
import java.util.List;

public record ContractRollupRequiredCodeRule(String message) implements ContractRollupRule {
    @Override
    public List<String> check(ContractRollup item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
