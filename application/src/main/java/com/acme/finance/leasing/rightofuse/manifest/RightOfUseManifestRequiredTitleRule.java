package com.acme.finance.leasing.rightofuse.manifest;

import java.util.ArrayList;
import java.util.List;

public record RightOfUseManifestRequiredTitleRule(String message) implements RightOfUseManifestRule {
    @Override
    public List<String> check(RightOfUseManifest item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
