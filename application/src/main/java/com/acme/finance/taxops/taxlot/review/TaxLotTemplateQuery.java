package com.acme.finance.taxops.taxlot.review;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects tax lot templates. Empty fields match all. */
public record TaxLotTemplateQuery(String channel, int minWindowDays, List<String> statuses, int limit) {
    public boolean matches(TaxLotTemplate item) {
        if (!"".equals(channel) && !Text.normalize(item.getChannel()).equals(Text.normalize(channel))) {
            return false;
        }
        if (item.getWindowDays() < minWindowDays) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<TaxLotTemplate> apply(List<TaxLotTemplate> items) {
        List<TaxLotTemplate> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
