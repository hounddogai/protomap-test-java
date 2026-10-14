package com.acme.finance.credit.limitbreach.agreement;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects strict limit breach agreements. Empty fields match all. */
public record StrictLimitBreachAgreementQuery(String locale, int minCreatedAt, List<String> statuses, int limit) {
    public boolean matches(StrictLimitBreachAgreement item) {
        if (!"".equals(locale) && !Text.normalize(item.getLocale()).equals(Text.normalize(locale))) {
            return false;
        }
        if (item.getCreatedAt() < minCreatedAt) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<StrictLimitBreachAgreement> apply(List<StrictLimitBreachAgreement> items) {
        List<StrictLimitBreachAgreement> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
