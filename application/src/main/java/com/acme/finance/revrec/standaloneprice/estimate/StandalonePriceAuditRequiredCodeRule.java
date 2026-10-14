package com.acme.finance.revrec.standaloneprice.estimate;

import java.util.ArrayList;
import java.util.List;

public record StandalonePriceAuditRequiredCodeRule(String message) implements StandalonePriceAuditRule {
    @Override
    public List<String> check(StandalonePriceAudit item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
