package com.acme.finance.credit.limitbreach.batch;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects regional limit breach agreements. Empty fields match all. */
public record RegionalLimitBreachAgreementQuery(String country, int minCreatedAt, List<String> statuses, int limit) {
    public boolean matches(RegionalLimitBreachAgreement item) {
        if (!"".equals(country) && !Text.normalize(item.getCountry()).equals(Text.normalize(country))) {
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

    public List<RegionalLimitBreachAgreement> apply(List<RegionalLimitBreachAgreement> items) {
        List<RegionalLimitBreachAgreement> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
