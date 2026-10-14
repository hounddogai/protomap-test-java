package com.acme.finance.credit.covenant.mapping;

import java.util.ArrayList;
import java.util.List;

public record CovenantCheckpointSegmentLengthRule(int maxLength) implements CovenantCheckpointRule {
    @Override
    public List<String> check(CovenantCheckpoint item) {
        int size = item.getSegment().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("segment is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
