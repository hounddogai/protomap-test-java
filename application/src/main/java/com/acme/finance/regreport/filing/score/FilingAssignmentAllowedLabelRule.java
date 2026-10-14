package com.acme.finance.regreport.filing.score;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record FilingAssignmentAllowedLabelRule(List<String> allowed) implements FilingAssignmentRule {
    @Override
    public List<String> check(FilingAssignment item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getLabel()))) {
            return new ArrayList<>(List.of(String.format("label %s is unknown", item.getLabel())));
        }
        return new ArrayList<>();
    }
}
