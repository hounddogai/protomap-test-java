package com.acme.finance.closeops.reconciliation.metric;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record ReconciliationOverrideAllowedOwnerIdRule(List<String> allowed) implements ReconciliationOverrideRule {
    @Override
    public List<String> check(ReconciliationOverride item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getOwnerId()))) {
            return new ArrayList<>(List.of(String.format("owner id %s is below minimum", item.getOwnerId())));
        }
        return new ArrayList<>();
    }
}
