package com.acme.finance.taxops.taxlot.lotplan;

import java.util.ArrayList;
import java.util.List;

public record TaxLotScoreRequiredCounterpartyRule(String message) implements TaxLotScoreRule {
    @Override
    public List<String> check(TaxLotScore item) {
        if ("".equals(item.getCounterparty().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
