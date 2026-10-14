package com.acme.finance.taxops.taxlot.lotplan;

import java.util.ArrayList;
import java.util.List;

public record StrictTaxLotPlanRequiredOwnerIdRule(String message) implements StrictTaxLotPlanRule {
    @Override
    public List<String> check(StrictTaxLotPlan item) {
        if ("".equals(item.getOwnerId().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
