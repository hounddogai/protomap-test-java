package com.acme.finance.spendctl.purchasecard.budget;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects purchase card manifests. Empty fields match all. */
public record PurchaseCardManifestQuery(String channel, double minCost, List<String> statuses, int limit) {
    public boolean matches(PurchaseCardManifest item) {
        if (!"".equals(channel) && !Text.normalize(item.getChannel()).equals(Text.normalize(channel))) {
            return false;
        }
        if (item.getCost() < minCost) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<PurchaseCardManifest> apply(List<PurchaseCardManifest> items) {
        List<PurchaseCardManifest> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
