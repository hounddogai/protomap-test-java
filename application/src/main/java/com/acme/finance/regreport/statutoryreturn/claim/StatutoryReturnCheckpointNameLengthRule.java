package com.acme.finance.regreport.statutoryreturn.claim;

import java.util.ArrayList;
import java.util.List;

public record StatutoryReturnCheckpointNameLengthRule(int maxLength) implements StatutoryReturnCheckpointRule {
    @Override
    public List<String> check(StatutoryReturnCheckpoint item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
