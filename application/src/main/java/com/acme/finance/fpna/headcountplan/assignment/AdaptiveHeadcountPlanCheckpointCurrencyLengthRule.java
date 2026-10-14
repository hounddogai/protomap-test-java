package com.acme.finance.fpna.headcountplan.assignment;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveHeadcountPlanCheckpointCurrencyLengthRule(
        int maxLength) implements AdaptiveHeadcountPlanCheckpointRule {
    @Override
    public List<String> check(AdaptiveHeadcountPlanCheckpoint item) {
        int size = item.getCurrency().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("currency is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
