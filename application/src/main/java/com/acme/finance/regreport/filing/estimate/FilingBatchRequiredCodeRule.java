package com.acme.finance.regreport.filing.estimate;

import java.util.ArrayList;
import java.util.List;

public record FilingBatchRequiredCodeRule(String message) implements FilingBatchRule {
    @Override
    public List<String> check(FilingBatch item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
