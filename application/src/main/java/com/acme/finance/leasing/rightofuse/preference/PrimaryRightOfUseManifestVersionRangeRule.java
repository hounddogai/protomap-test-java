package com.acme.finance.leasing.rightofuse.preference;

import java.util.ArrayList;
import java.util.List;

public record PrimaryRightOfUseManifestVersionRangeRule(int min, int max) implements PrimaryRightOfUseManifestRule {
    @Override
    public List<String> check(PrimaryRightOfUseManifest item) {
        int value = item.getVersion();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("version %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("version %s is above %s", value, max));
        }
        return problems;
    }
}
