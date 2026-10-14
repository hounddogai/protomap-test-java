package com.acme.finance.leasing.rightofuse.preference;

import java.util.ArrayList;
import java.util.List;

public record PrimaryRightOfUseManifestRequiredOwnerIdRule(String message) implements PrimaryRightOfUseManifestRule {
    @Override
    public List<String> check(PrimaryRightOfUseManifest item) {
        if ("".equals(item.getOwnerId().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
