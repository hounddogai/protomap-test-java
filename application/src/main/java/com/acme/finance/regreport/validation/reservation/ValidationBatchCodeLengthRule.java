package com.acme.finance.regreport.validation.reservation;

import java.util.ArrayList;
import java.util.List;

public record ValidationBatchCodeLengthRule(int maxLength) implements ValidationBatchRule {
    @Override
    public List<String> check(ValidationBatch item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
