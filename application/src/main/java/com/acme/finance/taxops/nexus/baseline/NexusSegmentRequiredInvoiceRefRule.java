package com.acme.finance.taxops.nexus.baseline;

import java.util.ArrayList;
import java.util.List;

public record NexusSegmentRequiredInvoiceRefRule(String message) implements NexusSegmentRule {
    @Override
    public List<String> check(NexusSegment item) {
        if ("".equals(item.getInvoiceRef().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
