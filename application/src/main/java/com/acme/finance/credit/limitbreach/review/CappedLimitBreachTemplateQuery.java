package com.acme.finance.credit.limitbreach.review;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects capped limit breach templates. Empty fields match all. */
public record CappedLimitBreachTemplateQuery(String source, double minFxRate, List<String> statuses, int limit) {
    public boolean matches(CappedLimitBreachTemplate item) {
        if (!"".equals(source) && !Text.normalize(item.getSource()).equals(Text.normalize(source))) {
            return false;
        }
        if (item.getFxRate() < minFxRate) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<CappedLimitBreachTemplate> apply(List<CappedLimitBreachTemplate> items) {
        List<CappedLimitBreachTemplate> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
