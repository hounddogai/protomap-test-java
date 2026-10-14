package com.acme.finance.leasing.rightofuse.allocation;

import java.util.ArrayList;
import java.util.List;

public record WeightedRightOfUseDraftCodeLengthRule(int maxLength) implements WeightedRightOfUseDraftRule {
    @Override
    public List<String> check(WeightedRightOfUseDraft item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
