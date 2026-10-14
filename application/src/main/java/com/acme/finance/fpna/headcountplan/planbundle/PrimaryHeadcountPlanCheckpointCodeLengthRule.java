package com.acme.finance.fpna.headcountplan.planbundle;

import java.util.ArrayList;
import java.util.List;

public record PrimaryHeadcountPlanCheckpointCodeLengthRule(
        int maxLength) implements PrimaryHeadcountPlanCheckpointRule {
    @Override
    public List<String> check(PrimaryHeadcountPlanCheckpoint item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
