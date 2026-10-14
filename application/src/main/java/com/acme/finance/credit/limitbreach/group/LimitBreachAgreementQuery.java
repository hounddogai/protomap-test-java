package com.acme.finance.credit.limitbreach.group;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects limit breach agreements. Empty fields match all. */
public record LimitBreachAgreementQuery(String country, double minExposure, List<String> statuses, int limit) {
    public boolean matches(LimitBreachAgreement item) {
        if (!"".equals(country) && !Text.normalize(item.getCountry()).equals(Text.normalize(country))) {
            return false;
        }
        if (item.getExposure() < minExposure) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<LimitBreachAgreement> apply(List<LimitBreachAgreement> items) {
        List<LimitBreachAgreement> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
