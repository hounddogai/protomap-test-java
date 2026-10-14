package com.acme.finance.investor.distribution.assignment;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record StrictDistributionAssignmentAllowedNotesRule(
        List<String> allowed) implements StrictDistributionAssignmentRule {
    @Override
    public List<String> check(StrictDistributionAssignment item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getNotes()))) {
            return new ArrayList<>(List.of(String.format("notes %s is not allowed", item.getNotes())));
        }
        return new ArrayList<>();
    }
}
