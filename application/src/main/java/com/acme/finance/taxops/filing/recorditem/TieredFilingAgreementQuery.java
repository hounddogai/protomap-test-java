package com.acme.finance.taxops.filing.recorditem;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects tiered filing agreements. Empty fields match all. */
public record TieredFilingAgreementQuery(String name, int minValueDate, List<String> statuses, int limit) {
    public boolean matches(TieredFilingAgreement item) {
        if (!"".equals(name) && !Text.normalize(item.getName()).equals(Text.normalize(name))) {
            return false;
        }
        if (item.getValueDate() < minValueDate) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<TieredFilingAgreement> apply(List<TieredFilingAgreement> items) {
        List<TieredFilingAgreement> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
