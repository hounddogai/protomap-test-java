package com.acme.finance.revrec.standaloneprice.estimate;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects standalone price templates. Empty fields match all. */
public record StandalonePriceTemplateQuery(String label, int minAttempts, List<String> statuses, int limit) {
    public boolean matches(StandalonePriceTemplate item) {
        if (!"".equals(label) && !Text.normalize(item.getLabel()).equals(Text.normalize(label))) {
            return false;
        }
        if (item.getAttempts() < minAttempts) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<StandalonePriceTemplate> apply(List<StandalonePriceTemplate> items) {
        List<StandalonePriceTemplate> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
