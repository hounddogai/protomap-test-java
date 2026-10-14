package com.acme.finance.leasing.lease.budget;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record GlobalLeaseManifestAllowedTitleRule(List<String> allowed) implements GlobalLeaseManifestRule {
    @Override
    public List<String> check(GlobalLeaseManifest item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getTitle()))) {
            return new ArrayList<>(List.of(String.format("title %s is expired", item.getTitle())));
        }
        return new ArrayList<>();
    }
}
