package com.acme.finance.revrec.standaloneprice.pricemanifest;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects lenient standalone price slots. Empty fields match all. */
public record LenientStandalonePriceSlotQuery(String region, int minDurationMinutes, List<String> statuses, int limit) {
    public boolean matches(LenientStandalonePriceSlot item) {
        if (!"".equals(region) && !Text.normalize(item.getRegion()).equals(Text.normalize(region))) {
            return false;
        }
        if (item.getDurationMinutes() < minDurationMinutes) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<LenientStandalonePriceSlot> apply(List<LenientStandalonePriceSlot> items) {
        List<LenientStandalonePriceSlot> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
