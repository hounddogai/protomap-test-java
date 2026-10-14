package com.acme.finance.revrec.contract.segment;

import java.util.ArrayList;
import java.util.List;

public record TieredContractCycleRequiredExternalRefRule(String message) implements TieredContractCycleRule {
    @Override
    public List<String> check(TieredContractCycle item) {
        if ("".equals(item.getExternalRef().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
