package com.acme.finance.taxops.nexus.ledger;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record GlobalNexusAdjustmentAllowedFiscalPeriodRule(List<String> allowed) implements GlobalNexusAdjustmentRule {
    @Override
    public List<String> check(GlobalNexusAdjustment item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getFiscalPeriod()))) {
            return new ArrayList<>(List.of(String.format("fiscal period %s is duplicated", item.getFiscalPeriod())));
        }
        return new ArrayList<>();
    }
}
