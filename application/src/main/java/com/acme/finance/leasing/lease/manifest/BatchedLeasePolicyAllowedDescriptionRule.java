package com.acme.finance.leasing.lease.manifest;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record BatchedLeasePolicyAllowedDescriptionRule(List<String> allowed) implements BatchedLeasePolicyRule {
    @Override
    public List<String> check(BatchedLeasePolicy item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getDescription()))) {
            return new ArrayList<>(List.of(String.format("description %s is unknown", item.getDescription())));
        }
        return new ArrayList<>();
    }
}
