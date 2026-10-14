package com.acme.finance.leasing.rightofuse.userollup;

import java.util.ArrayList;
import java.util.List;

public record RightOfUseScoreRequiredCategoryRule(String message) implements RightOfUseScoreRule {
    @Override
    public List<String> check(RightOfUseScore item) {
        if ("".equals(item.getCategory().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
