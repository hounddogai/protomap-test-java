package com.acme.finance.regreport.filing.estimate;

import java.util.ArrayList;
import java.util.List;

public record FilingBatchRequiredOwnerIdRule(String message) implements FilingBatchRule {
    @Override
    public List<String> check(FilingBatch item) {
        if ("".equals(item.getOwnerId().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
