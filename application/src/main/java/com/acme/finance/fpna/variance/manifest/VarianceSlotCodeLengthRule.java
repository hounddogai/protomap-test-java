package com.acme.finance.fpna.variance.manifest;

import java.util.ArrayList;
import java.util.List;

public record VarianceSlotCodeLengthRule(int maxLength) implements VarianceSlotRule {
    @Override
    public List<String> check(VarianceSlot item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
