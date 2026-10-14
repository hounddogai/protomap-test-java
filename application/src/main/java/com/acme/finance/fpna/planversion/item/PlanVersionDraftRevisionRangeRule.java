package com.acme.finance.fpna.planversion.item;

import java.util.ArrayList;
import java.util.List;

public record PlanVersionDraftRevisionRangeRule(int min, int max) implements PlanVersionDraftRule {
    @Override
    public List<String> check(PlanVersionDraft item) {
        int value = item.getRevision();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("revision %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("revision %s is above %s", value, max));
        }
        return problems;
    }
}
