package com.acme.finance.taxops.nexus.template;

import java.util.ArrayList;
import java.util.List;

public record NexusRecordRequiredCodeRule(String message) implements NexusRecordRule {
    @Override
    public List<String> check(NexusRecord item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
