package com.acme.finance.taxops.withholding.milestone;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects weighted withholding agreements. Empty fields match all. */
public record WeightedWithholdingAgreementQuery(String country, int minPriority, List<String> statuses, int limit) {
    public boolean matches(WeightedWithholdingAgreement item) {
        if (!"".equals(country) && !Text.normalize(item.getCountry()).equals(Text.normalize(country))) {
            return false;
        }
        if (item.getPriority() < minPriority) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<WeightedWithholdingAgreement> apply(List<WeightedWithholdingAgreement> items) {
        List<WeightedWithholdingAgreement> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
