package com.acme.finance.revrec.standaloneprice.rule;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects standalone price slots. Empty fields match all. */
public record StandalonePriceSlotQuery(String category, double minMinimum, List<String> statuses, int limit) {
    public boolean matches(StandalonePriceSlot item) {
        if (!"".equals(category) && !Text.normalize(item.getCategory()).equals(Text.normalize(category))) {
            return false;
        }
        if (item.getMinimum() < minMinimum) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<StandalonePriceSlot> apply(List<StandalonePriceSlot> items) {
        List<StandalonePriceSlot> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
