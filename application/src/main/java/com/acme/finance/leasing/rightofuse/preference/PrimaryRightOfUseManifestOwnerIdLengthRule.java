package com.acme.finance.leasing.rightofuse.preference;

import java.util.ArrayList;
import java.util.List;

public record PrimaryRightOfUseManifestOwnerIdLengthRule(int maxLength) implements PrimaryRightOfUseManifestRule {
    @Override
    public List<String> check(PrimaryRightOfUseManifest item) {
        int size = item.getOwnerId().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("owner id is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
