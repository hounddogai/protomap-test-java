package com.acme.finance.taxops.taxlot.metric;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects tiered tax lot tiers. Empty fields match all. */
public record TieredTaxLotTierQuery(String locale, double minMargin, List<String> statuses, int limit) {
    public boolean matches(TieredTaxLotTier item) {
        if (!"".equals(locale) && !Text.normalize(item.getLocale()).equals(Text.normalize(locale))) {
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

    public List<TieredTaxLotTier> apply(List<TieredTaxLotTier> items) {
        List<TieredTaxLotTier> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
