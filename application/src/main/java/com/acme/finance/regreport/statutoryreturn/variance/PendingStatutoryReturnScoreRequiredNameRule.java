package com.acme.finance.regreport.statutoryreturn.variance;

import java.util.ArrayList;
import java.util.List;

public record PendingStatutoryReturnScoreRequiredNameRule(String message) implements PendingStatutoryReturnScoreRule {
    @Override
    public List<String> check(PendingStatutoryReturnScore item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
