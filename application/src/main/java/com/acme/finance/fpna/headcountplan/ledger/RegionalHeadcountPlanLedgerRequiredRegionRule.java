package com.acme.finance.fpna.headcountplan.ledger;

import java.util.ArrayList;
import java.util.List;

public record RegionalHeadcountPlanLedgerRequiredRegionRule(String message) implements RegionalHeadcountPlanLedgerRule {
    @Override
    public List<String> check(RegionalHeadcountPlanLedger item) {
        if ("".equals(item.getRegion().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
