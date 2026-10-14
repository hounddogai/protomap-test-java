package com.acme.finance.fpna.scenario.draft;

import java.util.ArrayList;
import java.util.List;

public record ScenarioDraftSourceLengthRule(int maxLength) implements ScenarioDraftRule {
    @Override
    public List<String> check(ScenarioDraft item) {
        int size = item.getSource().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("source is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
