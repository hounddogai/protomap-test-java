package com.acme.finance.revrec.standaloneprice.bundle;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects pending standalone price tiers. Empty fields match all. */
public record PendingStandalonePriceTierQuery(String category, int minQuantity, List<String> statuses, int limit) {
    public boolean matches(PendingStandalonePriceTier item) {
        if (!"".equals(category) && !Text.normalize(item.getCategory()).equals(Text.normalize(category))) {
            return false;
        }
        if (item.getQuantity() < minQuantity) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<PendingStandalonePriceTier> apply(List<PendingStandalonePriceTier> items) {
        List<PendingStandalonePriceTier> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
