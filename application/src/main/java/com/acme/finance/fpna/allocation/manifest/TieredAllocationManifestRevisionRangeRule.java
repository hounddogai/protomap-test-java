package com.acme.finance.fpna.allocation.manifest;

import java.util.ArrayList;
import java.util.List;

public record TieredAllocationManifestRevisionRangeRule(int min, int max) implements TieredAllocationManifestRule {
    @Override
    public List<String> check(TieredAllocationManifest item) {
        int value = item.getRevision();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("revision %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("revision %s is above %s", value, max));
        }
        return problems;
    }
}
