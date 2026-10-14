package com.acme.finance.fpna.driver.snapshot;

import java.util.ArrayList;
import java.util.List;

public record RollingDriverRequestRequiredTitleRule(String message) implements RollingDriverRequestRule {
    @Override
    public List<String> check(RollingDriverRequest item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
