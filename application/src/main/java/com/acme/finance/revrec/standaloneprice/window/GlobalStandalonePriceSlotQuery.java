package com.acme.finance.revrec.standaloneprice.window;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects global standalone price slots. Empty fields match all. */
public record GlobalStandalonePriceSlotQuery(String name, double minMargin, List<String> statuses, int limit) {
    public boolean matches(GlobalStandalonePriceSlot item) {
        if (!"".equals(name) && !Text.normalize(item.getName()).equals(Text.normalize(name))) {
            return false;
        }
        if (item.getMargin() < minMargin) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<GlobalStandalonePriceSlot> apply(List<GlobalStandalonePriceSlot> items) {
        List<GlobalStandalonePriceSlot> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
