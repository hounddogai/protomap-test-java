package com.acme.finance.closeops.reconciliation.budget;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record ReconciliationSummaryAllowedCounterpartyRule(List<String> allowed) implements ReconciliationSummaryRule {
    @Override
    public List<String> check(ReconciliationSummary item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCounterparty()))) {
            return new ArrayList<>(List.of(String.format("counterparty %s is below minimum", item.getCounterparty())));
        }
        return new ArrayList<>();
    }
}
