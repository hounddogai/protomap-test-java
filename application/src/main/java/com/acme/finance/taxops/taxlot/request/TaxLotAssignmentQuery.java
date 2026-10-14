package com.acme.finance.taxops.taxlot.request;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects tax lot assignments. Empty fields match all. */
public record TaxLotAssignmentQuery(String locale, int minExpiresAt, List<String> statuses, int limit) {
    public boolean matches(TaxLotAssignment item) {
        if (!"".equals(locale) && !Text.normalize(item.getLocale()).equals(Text.normalize(locale))) {
            return false;
        }
        if (item.getExpiresAt() < minExpiresAt) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<TaxLotAssignment> apply(List<TaxLotAssignment> items) {
        List<TaxLotAssignment> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
