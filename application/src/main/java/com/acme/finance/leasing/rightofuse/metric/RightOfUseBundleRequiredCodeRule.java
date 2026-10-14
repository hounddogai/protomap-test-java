package com.acme.finance.leasing.rightofuse.metric;

import java.util.ArrayList;
import java.util.List;

public record RightOfUseBundleRequiredCodeRule(String message) implements RightOfUseBundleRule {
    @Override
    public List<String> check(RightOfUseBundle item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
