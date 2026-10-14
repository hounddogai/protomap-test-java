package com.acme.finance.fpna.headcountplan.ledger;

import java.util.ArrayList;
import java.util.List;

public record HeadcountPlanCheckpointLocaleLengthRule(int maxLength) implements HeadcountPlanCheckpointRule {
    @Override
    public List<String> check(HeadcountPlanCheckpoint item) {
        int size = item.getLocale().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("locale is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
