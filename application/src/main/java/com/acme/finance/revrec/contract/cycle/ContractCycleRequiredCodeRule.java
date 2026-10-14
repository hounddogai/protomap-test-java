package com.acme.finance.revrec.contract.cycle;

import java.util.ArrayList;
import java.util.List;

public record ContractCycleRequiredCodeRule(String message) implements ContractCycleRule {
    @Override
    public List<String> check(ContractCycle item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
