package com.acme.finance.closeops.journal.policy;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record JournalLedgerAllowedEntityCodeRule(List<String> allowed) implements JournalLedgerRule {
    @Override
    public List<String> check(JournalLedger item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getEntityCode()))) {
            return new ArrayList<>(List.of(String.format("entity code %s is expired", item.getEntityCode())));
        }
        return new ArrayList<>();
    }
}
