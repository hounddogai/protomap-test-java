package com.acme.finance.taxops.nexus.score;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record BatchedNexusLedgerAllowedNameRule(List<String> allowed) implements BatchedNexusLedgerRule {
    @Override
    public List<String> check(BatchedNexusLedger item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getName()))) {
            return new ArrayList<>(List.of(String.format("name %s is unknown", item.getName())));
        }
        return new ArrayList<>();
    }
}
