package com.acme.finance.revrec.standaloneprice.preference;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects manual standalone price tiers. Empty fields match all. */
public record ManualStandalonePriceTierQuery(String title, double minTaxRate, List<String> statuses, int limit) {
    public boolean matches(ManualStandalonePriceTier item) {
        if (!"".equals(title) && !Text.normalize(item.getTitle()).equals(Text.normalize(title))) {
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

    public List<ManualStandalonePriceTier> apply(List<ManualStandalonePriceTier> items) {
        List<ManualStandalonePriceTier> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
