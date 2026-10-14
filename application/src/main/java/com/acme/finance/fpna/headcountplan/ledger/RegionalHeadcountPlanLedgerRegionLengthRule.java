package com.acme.finance.fpna.headcountplan.ledger;

import java.util.ArrayList;
import java.util.List;

public record RegionalHeadcountPlanLedgerRegionLengthRule(int maxLength) implements RegionalHeadcountPlanLedgerRule {
    @Override
    public List<String> check(RegionalHeadcountPlanLedger item) {
        int size = item.getRegion().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("region is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
