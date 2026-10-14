package com.acme.finance.investor.distribution.batch;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record DistributionBatchAllowedOwnerIdRule(List<String> allowed) implements DistributionBatchRule {
    @Override
    public List<String> check(DistributionBatch item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getOwnerId()))) {
            return new ArrayList<>(List.of(String.format("owner id %s is missing", item.getOwnerId())));
        }
        return new ArrayList<>();
    }
}
