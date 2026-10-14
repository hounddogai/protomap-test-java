package com.acme.finance.investor.capitalcall.ledger;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record LenientCapitalCallLedgerAllowedLabelRule(List<String> allowed) implements LenientCapitalCallLedgerRule {
    @Override
    public List<String> check(LenientCapitalCallLedger item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getLabel()))) {
            return new ArrayList<>(List.of(String.format("label %s is missing", item.getLabel())));
        }
        return new ArrayList<>();
    }
}
