package com.acme.finance.revrec.billing.checkpoint;

import java.util.ArrayList;
import java.util.List;

public record BillingCheckpointEntityCodeLengthRule(int maxLength) implements BillingCheckpointRule {
    @Override
    public List<String> check(BillingCheckpoint item) {
        int size = item.getEntityCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("entity code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
