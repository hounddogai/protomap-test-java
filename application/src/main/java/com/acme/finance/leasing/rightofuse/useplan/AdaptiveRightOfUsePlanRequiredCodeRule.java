package com.acme.finance.leasing.rightofuse.useplan;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveRightOfUsePlanRequiredCodeRule(String message) implements AdaptiveRightOfUsePlanRule {
    @Override
    public List<String> check(AdaptiveRightOfUsePlan item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
