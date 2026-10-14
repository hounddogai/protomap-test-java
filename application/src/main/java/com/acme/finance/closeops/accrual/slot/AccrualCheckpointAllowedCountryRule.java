package com.acme.finance.closeops.accrual.slot;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record AccrualCheckpointAllowedCountryRule(List<String> allowed) implements AccrualCheckpointRule {
    @Override
    public List<String> check(AccrualCheckpoint item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCountry()))) {
            return new ArrayList<>(List.of(String.format("country %s is duplicated", item.getCountry())));
        }
        return new ArrayList<>();
    }
}
