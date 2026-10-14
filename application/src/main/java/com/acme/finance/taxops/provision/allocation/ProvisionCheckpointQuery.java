package com.acme.finance.taxops.provision.allocation;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects provision checkpoints. Empty fields match all. */
public record ProvisionCheckpointQuery(String label, int minStartsAt, List<String> statuses, int limit) {
    public boolean matches(ProvisionCheckpoint item) {
        if (!"".equals(label) && !Text.normalize(item.getLabel()).equals(Text.normalize(label))) {
            return false;
        }
        if (item.getStartsAt() < minStartsAt) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<ProvisionCheckpoint> apply(List<ProvisionCheckpoint> items) {
        List<ProvisionCheckpoint> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
