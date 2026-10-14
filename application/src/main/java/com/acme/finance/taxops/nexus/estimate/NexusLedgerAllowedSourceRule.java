package com.acme.finance.taxops.nexus.estimate;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record NexusLedgerAllowedSourceRule(List<String> allowed) implements NexusLedgerRule {
    @Override
    public List<String> check(NexusLedger item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getSource()))) {
            return new ArrayList<>(List.of(String.format("source %s is expired", item.getSource())));
        }
        return new ArrayList<>();
    }
}
