package com.acme.finance.credit.covenant.rule;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record CovenantEntryAllowedLabelRule(List<String> allowed) implements CovenantEntryRule {
    @Override
    public List<String> check(CovenantEntry item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getLabel()))) {
            return new ArrayList<>(List.of(String.format("label %s is below minimum", item.getLabel())));
        }
        return new ArrayList<>();
    }
}
