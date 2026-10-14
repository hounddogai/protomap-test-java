package com.acme.finance.regreport.statutoryreturn.assignment;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record StatutoryReturnAssignmentAllowedTitleRule(List<String> allowed) implements StatutoryReturnAssignmentRule {
    @Override
    public List<String> check(StatutoryReturnAssignment item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getTitle()))) {
            return new ArrayList<>(List.of(String.format("title %s is out of range", item.getTitle())));
        }
        return new ArrayList<>();
    }
}
