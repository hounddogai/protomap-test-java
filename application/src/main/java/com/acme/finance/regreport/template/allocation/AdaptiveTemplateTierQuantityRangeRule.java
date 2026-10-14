package com.acme.finance.regreport.template.allocation;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveTemplateTierQuantityRangeRule(int min, int max) implements AdaptiveTemplateTierRule {
    @Override
    public List<String> check(AdaptiveTemplateTier item) {
        int value = item.getQuantity();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("quantity %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
