package com.acme.finance.fpna.headcountplan.checkpoint;

import java.util.ArrayList;
import java.util.List;

public record PendingHeadcountPlanCheckpointLocaleLengthRule(
        int maxLength) implements PendingHeadcountPlanCheckpointRule {
    @Override
    public List<String> check(PendingHeadcountPlanCheckpoint item) {
        int size = item.getLocale().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("locale is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
