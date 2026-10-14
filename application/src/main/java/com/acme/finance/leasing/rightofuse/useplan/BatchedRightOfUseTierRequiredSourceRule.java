package com.acme.finance.leasing.rightofuse.useplan;

import java.util.ArrayList;
import java.util.List;

public record BatchedRightOfUseTierRequiredSourceRule(String message) implements BatchedRightOfUseTierRule {
    @Override
    public List<String> check(BatchedRightOfUseTier item) {
        if ("".equals(item.getSource().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
