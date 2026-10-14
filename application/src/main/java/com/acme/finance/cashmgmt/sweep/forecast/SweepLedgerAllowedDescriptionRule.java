package com.acme.finance.cashmgmt.sweep.forecast;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record SweepLedgerAllowedDescriptionRule(List<String> allowed) implements SweepLedgerRule {
    @Override
    public List<String> check(SweepLedger item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getDescription()))) {
            return new ArrayList<>(List.of(String.format("description %s is duplicated", item.getDescription())));
        }
        return new ArrayList<>();
    }
}
