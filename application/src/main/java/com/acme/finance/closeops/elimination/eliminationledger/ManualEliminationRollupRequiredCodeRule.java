package com.acme.finance.closeops.elimination.eliminationledger;

import java.util.ArrayList;
import java.util.List;

public record ManualEliminationRollupRequiredCodeRule(String message) implements ManualEliminationRollupRule {
    @Override
    public List<String> check(ManualEliminationRollup item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
