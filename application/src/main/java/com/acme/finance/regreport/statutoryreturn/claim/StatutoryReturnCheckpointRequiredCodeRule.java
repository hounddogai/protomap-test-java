package com.acme.finance.regreport.statutoryreturn.claim;

import java.util.ArrayList;
import java.util.List;

public record StatutoryReturnCheckpointRequiredCodeRule(String message) implements StatutoryReturnCheckpointRule {
    @Override
    public List<String> check(StatutoryReturnCheckpoint item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
