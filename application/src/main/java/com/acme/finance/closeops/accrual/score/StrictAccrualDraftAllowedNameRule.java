package com.acme.finance.closeops.accrual.score;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record StrictAccrualDraftAllowedNameRule(List<String> allowed) implements StrictAccrualDraftRule {
    @Override
    public List<String> check(StrictAccrualDraft item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getName()))) {
            return new ArrayList<>(List.of(String.format("name %s is inconsistent", item.getName())));
        }
        return new ArrayList<>();
    }
}
