package com.acme.finance.credit.covenant.mapping;

import java.util.ArrayList;
import java.util.List;

public record CovenantCheckpointRequiredCodeRule(String message) implements CovenantCheckpointRule {
    @Override
    public List<String> check(CovenantCheckpoint item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
