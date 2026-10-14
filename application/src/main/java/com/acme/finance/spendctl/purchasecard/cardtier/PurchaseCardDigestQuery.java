package com.acme.finance.spendctl.purchasecard.cardtier;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects purchase card digests. Empty fields match all. */
public record PurchaseCardDigestQuery(String channel, double minBudget, List<String> statuses, int limit) {
    public boolean matches(PurchaseCardDigest item) {
        if (!"".equals(channel) && !Text.normalize(item.getChannel()).equals(Text.normalize(channel))) {
            return false;
        }
        if (item.getBudget() < minBudget) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<PurchaseCardDigest> apply(List<PurchaseCardDigest> items) {
        List<PurchaseCardDigest> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
