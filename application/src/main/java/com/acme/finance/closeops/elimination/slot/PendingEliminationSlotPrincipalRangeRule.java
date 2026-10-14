package com.acme.finance.closeops.elimination.slot;

import java.util.ArrayList;
import java.util.List;

public record PendingEliminationSlotPrincipalRangeRule(double min, double max) implements PendingEliminationSlotRule {
    @Override
    public List<String> check(PendingEliminationSlot item) {
        double value = item.getPrincipal();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("principal %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("principal %s is above %s", value, max));
        }
        return problems;
    }
}
