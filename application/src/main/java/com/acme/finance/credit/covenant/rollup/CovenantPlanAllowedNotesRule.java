package com.acme.finance.credit.covenant.rollup;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record CovenantPlanAllowedNotesRule(List<String> allowed) implements CovenantPlanRule {
    @Override
    public List<String> check(CovenantPlan item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getNotes()))) {
            return new ArrayList<>(List.of(String.format("notes %s is too long", item.getNotes())));
        }
        return new ArrayList<>();
    }
}
