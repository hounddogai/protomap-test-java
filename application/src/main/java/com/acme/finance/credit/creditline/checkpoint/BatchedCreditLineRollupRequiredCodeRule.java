package com.acme.finance.credit.creditline.checkpoint;

import java.util.ArrayList;
import java.util.List;

public record BatchedCreditLineRollupRequiredCodeRule(String message) implements BatchedCreditLineRollupRule {
    @Override
    public List<String> check(BatchedCreditLineRollup item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
