package com.acme.finance.leasing.rightofuse.plan;

import java.util.ArrayList;
import java.util.List;

public record CappedRightOfUsePlanRequiredLabelRule(String message) implements CappedRightOfUsePlanRule {
    @Override
    public List<String> check(CappedRightOfUsePlan item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
