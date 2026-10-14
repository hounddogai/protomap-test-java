package com.acme.finance.fpna.driver.summary;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveDriverWindowRequiredEntityCodeRule(String message) implements AdaptiveDriverWindowRule {
    @Override
    public List<String> check(AdaptiveDriverWindow item) {
        if ("".equals(item.getEntityCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
