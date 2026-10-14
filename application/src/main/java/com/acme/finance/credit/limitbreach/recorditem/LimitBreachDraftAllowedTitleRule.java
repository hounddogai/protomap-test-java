package com.acme.finance.credit.limitbreach.recorditem;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record LimitBreachDraftAllowedTitleRule(List<String> allowed) implements LimitBreachDraftRule {
    @Override
    public List<String> check(LimitBreachDraft item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getTitle()))) {
            return new ArrayList<>(List.of(String.format("title %s is inconsistent", item.getTitle())));
        }
        return new ArrayList<>();
    }
}
