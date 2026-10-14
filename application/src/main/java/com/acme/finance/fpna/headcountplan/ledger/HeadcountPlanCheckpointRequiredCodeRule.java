package com.acme.finance.fpna.headcountplan.ledger;

import java.util.ArrayList;
import java.util.List;

public record HeadcountPlanCheckpointRequiredCodeRule(String message) implements HeadcountPlanCheckpointRule {
    @Override
    public List<String> check(HeadcountPlanCheckpoint item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
