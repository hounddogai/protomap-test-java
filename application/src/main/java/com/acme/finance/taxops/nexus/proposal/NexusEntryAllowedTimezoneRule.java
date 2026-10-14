package com.acme.finance.taxops.nexus.proposal;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record NexusEntryAllowedTimezoneRule(List<String> allowed) implements NexusEntryRule {
    @Override
    public List<String> check(NexusEntry item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getTimezone()))) {
            return new ArrayList<>(List.of(String.format("timezone %s is inconsistent", item.getTimezone())));
        }
        return new ArrayList<>();
    }
}
