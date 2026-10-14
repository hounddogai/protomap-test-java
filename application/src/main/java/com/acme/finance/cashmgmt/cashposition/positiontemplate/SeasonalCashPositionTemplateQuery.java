package com.acme.finance.cashmgmt.cashposition.positiontemplate;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects seasonal cash position templates. Empty fields match all. */
public record SeasonalCashPositionTemplateQuery(String label, int minWindowDays, List<String> statuses, int limit) {
    public boolean matches(SeasonalCashPositionTemplate item) {
        if (!"".equals(label) && !Text.normalize(item.getLabel()).equals(Text.normalize(label))) {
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

    public List<SeasonalCashPositionTemplate> apply(List<SeasonalCashPositionTemplate> items) {
        List<SeasonalCashPositionTemplate> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
