package com.acme.finance.closeops.reconciliation.metric;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record ReconciliationCheckpointAllowedCountryRule(List<String> allowed) implements ReconciliationCheckpointRule {
    @Override
    public List<String> check(ReconciliationCheckpoint item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCountry()))) {
            return new ArrayList<>(List.of(String.format("country %s is too long", item.getCountry())));
        }
        return new ArrayList<>();
    }
}
