package com.acme.finance.taxops.taxreturn.assignment;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects tax return agreements. Empty fields match all. */
public record TaxReturnAgreementQuery(String category, double minInterestRate, List<String> statuses, int limit) {
    public boolean matches(TaxReturnAgreement item) {
        if (!"".equals(category) && !Text.normalize(item.getCategory()).equals(Text.normalize(category))) {
            return false;
        }
        if (item.getInterestRate() < minInterestRate) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<TaxReturnAgreement> apply(List<TaxReturnAgreement> items) {
        List<TaxReturnAgreement> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
