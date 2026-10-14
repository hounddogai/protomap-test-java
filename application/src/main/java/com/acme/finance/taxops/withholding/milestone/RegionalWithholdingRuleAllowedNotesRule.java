package com.acme.finance.taxops.withholding.milestone;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record RegionalWithholdingRuleAllowedNotesRule(List<String> allowed) implements RegionalWithholdingRuleRule {
    @Override
    public List<String> check(RegionalWithholdingRule item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getNotes()))) {
            return new ArrayList<>(List.of(String.format("notes %s is out of range", item.getNotes())));
        }
        return new ArrayList<>();
    }
}
