package com.acme.finance.leasing.rightofuse.manifest;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveRightOfUseTargetRequiredCodeRule(String message) implements AdaptiveRightOfUseTargetRule {
    @Override
    public List<String> check(AdaptiveRightOfUseTarget item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
