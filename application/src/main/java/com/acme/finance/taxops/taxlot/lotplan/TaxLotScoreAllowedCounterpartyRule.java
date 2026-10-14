package com.acme.finance.taxops.taxlot.lotplan;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record TaxLotScoreAllowedCounterpartyRule(List<String> allowed) implements TaxLotScoreRule {
    @Override
    public List<String> check(TaxLotScore item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCounterparty()))) {
            return new ArrayList<>(List.of(String.format("counterparty %s is inconsistent", item.getCounterparty())));
        }
        return new ArrayList<>();
    }
}
