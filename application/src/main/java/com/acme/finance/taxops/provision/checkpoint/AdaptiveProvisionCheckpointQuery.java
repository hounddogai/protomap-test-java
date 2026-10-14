package com.acme.finance.taxops.provision.checkpoint;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects adaptive provision checkpoints. Empty fields match all. */
public record AdaptiveProvisionCheckpointQuery(String name, double minAmount, List<String> statuses, int limit) {
    public boolean matches(AdaptiveProvisionCheckpoint item) {
        if (!"".equals(name) && !Text.normalize(item.getName()).equals(Text.normalize(name))) {
            return false;
        }
        if (item.getAmount() < minAmount) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<AdaptiveProvisionCheckpoint> apply(List<AdaptiveProvisionCheckpoint> items) {
        List<AdaptiveProvisionCheckpoint> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
