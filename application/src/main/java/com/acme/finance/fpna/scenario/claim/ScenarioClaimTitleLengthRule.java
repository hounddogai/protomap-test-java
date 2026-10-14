package com.acme.finance.fpna.scenario.claim;

import java.util.ArrayList;
import java.util.List;

public record ScenarioClaimTitleLengthRule(int maxLength) implements ScenarioClaimRule {
    @Override
    public List<String> check(ScenarioClaim item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
