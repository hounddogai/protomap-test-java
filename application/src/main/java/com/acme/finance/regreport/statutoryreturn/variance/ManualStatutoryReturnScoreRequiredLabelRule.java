package com.acme.finance.regreport.statutoryreturn.variance;

import java.util.ArrayList;
import java.util.List;

public record ManualStatutoryReturnScoreRequiredLabelRule(String message) implements ManualStatutoryReturnScoreRule {
    @Override
    public List<String> check(ManualStatutoryReturnScore item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
