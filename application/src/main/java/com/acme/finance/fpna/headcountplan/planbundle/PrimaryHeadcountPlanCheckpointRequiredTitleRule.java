package com.acme.finance.fpna.headcountplan.planbundle;

import java.util.ArrayList;
import java.util.List;

public record PrimaryHeadcountPlanCheckpointRequiredTitleRule(
        String message) implements PrimaryHeadcountPlanCheckpointRule {
    @Override
    public List<String> check(PrimaryHeadcountPlanCheckpoint item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
