package com.acme.finance.revrec.standaloneprice.estimate;

import java.util.ArrayList;
import java.util.List;

public record StandalonePriceAuditRequiredTitleRule(String message) implements StandalonePriceAuditRule {
    @Override
    public List<String> check(StandalonePriceAudit item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
