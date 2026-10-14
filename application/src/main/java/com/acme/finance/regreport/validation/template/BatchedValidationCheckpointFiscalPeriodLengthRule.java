package com.acme.finance.regreport.validation.template;

import java.util.ArrayList;
import java.util.List;

public record BatchedValidationCheckpointFiscalPeriodLengthRule(
        int maxLength) implements BatchedValidationCheckpointRule {
    @Override
    public List<String> check(BatchedValidationCheckpoint item) {
        int size = item.getFiscalPeriod().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("fiscal period is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
