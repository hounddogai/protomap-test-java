package com.acme.finance.closeops.reconciliation.rule;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record ReconciliationDraftAllowedLabelRule(List<String> allowed) implements ReconciliationDraftRule {
    @Override
    public List<String> check(ReconciliationDraft item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getLabel()))) {
            return new ArrayList<>(List.of(String.format("label %s is too long", item.getLabel())));
        }
        return new ArrayList<>();
    }
}
