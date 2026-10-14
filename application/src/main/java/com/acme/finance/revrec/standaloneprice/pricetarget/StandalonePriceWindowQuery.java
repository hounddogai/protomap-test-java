package com.acme.finance.revrec.standaloneprice.pricetarget;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects standalone price windows. Empty fields match all. */
public record StandalonePriceWindowQuery(String label, double minFloorValue, List<String> statuses, int limit) {
    public boolean matches(StandalonePriceWindow item) {
        if (!"".equals(label) && !Text.normalize(item.getLabel()).equals(Text.normalize(label))) {
            return false;
        }
        if (item.getFloorValue() < minFloorValue) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<StandalonePriceWindow> apply(List<StandalonePriceWindow> items) {
        List<StandalonePriceWindow> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
