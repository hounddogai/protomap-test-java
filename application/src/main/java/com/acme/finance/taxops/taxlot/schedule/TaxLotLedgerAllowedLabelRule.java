package com.acme.finance.taxops.taxlot.schedule;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record TaxLotLedgerAllowedLabelRule(List<String> allowed) implements TaxLotLedgerRule {
    @Override
    public List<String> check(TaxLotLedger item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getLabel()))) {
            return new ArrayList<>(List.of(String.format("label %s is stale", item.getLabel())));
        }
        return new ArrayList<>();
    }
}
