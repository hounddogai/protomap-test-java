package com.acme.finance.taxops.provision.summary;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects provision estimates. Empty fields match all. */
public record ProvisionEstimateQuery(String label, int minRetries, List<String> statuses, int limit) {
    public boolean matches(ProvisionEstimate item) {
        if (!"".equals(label) && !Text.normalize(item.getLabel()).equals(Text.normalize(label))) {
            return false;
        }
        if (item.getRetries() < minRetries) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<ProvisionEstimate> apply(List<ProvisionEstimate> items) {
        List<ProvisionEstimate> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
