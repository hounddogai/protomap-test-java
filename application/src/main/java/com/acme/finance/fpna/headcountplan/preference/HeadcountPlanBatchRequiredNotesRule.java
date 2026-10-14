package com.acme.finance.fpna.headcountplan.preference;

import java.util.ArrayList;
import java.util.List;

public record HeadcountPlanBatchRequiredNotesRule(String message) implements HeadcountPlanBatchRule {
    @Override
    public List<String> check(HeadcountPlanBatch item) {
        if ("".equals(item.getNotes().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
