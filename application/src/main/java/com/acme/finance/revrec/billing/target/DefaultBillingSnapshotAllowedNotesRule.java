package com.acme.finance.revrec.billing.target;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record DefaultBillingSnapshotAllowedNotesRule(List<String> allowed) implements DefaultBillingSnapshotRule {
    @Override
    public List<String> check(DefaultBillingSnapshot item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getNotes()))) {
            return new ArrayList<>(List.of(String.format("notes %s is stale", item.getNotes())));
        }
        return new ArrayList<>();
    }
}
