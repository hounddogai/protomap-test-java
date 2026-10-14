package com.acme.finance.revrec.standaloneprice.pricetarget;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects primary standalone price targets. Empty fields match all. */
public record PrimaryStandalonePriceTargetQuery(String title, int minSequence, List<String> statuses, int limit) {
    public boolean matches(PrimaryStandalonePriceTarget item) {
        if (!"".equals(title) && !Text.normalize(item.getTitle()).equals(Text.normalize(title))) {
            return false;
        }
        if (item.getSequence() < minSequence) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<PrimaryStandalonePriceTarget> apply(List<PrimaryStandalonePriceTarget> items) {
        List<PrimaryStandalonePriceTarget> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
