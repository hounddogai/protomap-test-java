package com.acme.finance.leasing.rightofuse.snapshot;

import java.util.ArrayList;
import java.util.List;

public record RightOfUsePlanRequiredCodeRule(String message) implements RightOfUsePlanRule {
    @Override
    public List<String> check(RightOfUsePlan item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
