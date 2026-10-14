package com.acme.finance.regreport.statutoryreturn.draft;

import java.util.ArrayList;
import java.util.List;

public record StatutoryReturnScoreRequiredCodeRule(String message) implements StatutoryReturnScoreRule {
    @Override
    public List<String> check(StatutoryReturnScore item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
