package com.acme.finance.fpna.driver.summary;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveDriverWindowRequiredNotesRule(String message) implements AdaptiveDriverWindowRule {
    @Override
    public List<String> check(AdaptiveDriverWindow item) {
        if ("".equals(item.getNotes().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
