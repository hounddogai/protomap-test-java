package com.acme.finance.leasing.rightofuse.segment;

import java.util.ArrayList;
import java.util.List;

public record RightOfUseVarianceRequiredCodeRule(String message) implements RightOfUseVarianceRule {
    @Override
    public List<String> check(RightOfUseVariance item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
