package com.acme.finance.closeops.reconciliation.agreement;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record ReconciliationTierAllowedCounterpartyRule(List<String> allowed) implements ReconciliationTierRule {
    @Override
    public List<String> check(ReconciliationTier item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCounterparty()))) {
            return new ArrayList<>(List.of(String.format("counterparty %s is below minimum", item.getCounterparty())));
        }
        return new ArrayList<>();
    }
}
