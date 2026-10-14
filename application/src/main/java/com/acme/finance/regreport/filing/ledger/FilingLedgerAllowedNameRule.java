package com.acme.finance.regreport.filing.ledger;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record FilingLedgerAllowedNameRule(List<String> allowed) implements FilingLedgerRule {
    @Override
    public List<String> check(FilingLedger item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getName()))) {
            return new ArrayList<>(List.of(String.format("name %s is not allowed", item.getName())));
        }
        return new ArrayList<>();
    }
}
