package com.acme.finance.spendctl.policybreach.recorditem;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects batched policy breach manifests. Empty fields match all. */
public record BatchedPolicyBreachManifestQuery(String source, double minTaxRate, List<String> statuses, int limit) {
    public boolean matches(BatchedPolicyBreachManifest item) {
        if (!"".equals(source) && !Text.normalize(item.getSource()).equals(Text.normalize(source))) {
            return false;
        }
        if (item.getTaxRate() < minTaxRate) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<BatchedPolicyBreachManifest> apply(List<BatchedPolicyBreachManifest> items) {
        List<BatchedPolicyBreachManifest> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
