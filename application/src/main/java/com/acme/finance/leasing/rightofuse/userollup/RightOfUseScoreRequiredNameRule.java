package com.acme.finance.leasing.rightofuse.userollup;

import java.util.ArrayList;
import java.util.List;

public record RightOfUseScoreRequiredNameRule(String message) implements RightOfUseScoreRule {
    @Override
    public List<String> check(RightOfUseScore item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
