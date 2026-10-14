package com.acme.finance.credit.creditline.plan;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects weighted credit line plans. Empty fields match all. */
public record WeightedCreditLinePlanQuery(String locale, int minWindowDays, List<String> statuses, int limit) {
    public boolean matches(WeightedCreditLinePlan item) {
        if (!"".equals(locale) && !Text.normalize(item.getLocale()).equals(Text.normalize(locale))) {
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

    public List<WeightedCreditLinePlan> apply(List<WeightedCreditLinePlan> items) {
        List<WeightedCreditLinePlan> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
