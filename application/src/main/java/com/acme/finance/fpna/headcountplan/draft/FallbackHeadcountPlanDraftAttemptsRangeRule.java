package com.acme.finance.fpna.headcountplan.draft;

import java.util.ArrayList;
import java.util.List;

public record FallbackHeadcountPlanDraftAttemptsRangeRule(int min, int max) implements FallbackHeadcountPlanDraftRule {
    @Override
    public List<String> check(FallbackHeadcountPlanDraft item) {
        int value = item.getAttempts();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("attempts %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("attempts %s is above %s", value, max));
        }
        return problems;
    }
}
