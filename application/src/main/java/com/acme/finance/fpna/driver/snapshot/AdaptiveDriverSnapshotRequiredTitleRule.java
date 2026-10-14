package com.acme.finance.fpna.driver.snapshot;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveDriverSnapshotRequiredTitleRule(String message) implements AdaptiveDriverSnapshotRule {
    @Override
    public List<String> check(AdaptiveDriverSnapshot item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
