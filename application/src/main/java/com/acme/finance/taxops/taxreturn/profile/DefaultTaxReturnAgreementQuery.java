package com.acme.finance.taxops.taxreturn.profile;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects default tax return agreements. Empty fields match all. */
public record DefaultTaxReturnAgreementQuery(String name, double minWeight, List<String> statuses, int limit) {
    public boolean matches(DefaultTaxReturnAgreement item) {
        if (!"".equals(name) && !Text.normalize(item.getName()).equals(Text.normalize(name))) {
            return false;
        }
        if (item.getWeight() < minWeight) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<DefaultTaxReturnAgreement> apply(List<DefaultTaxReturnAgreement> items) {
        List<DefaultTaxReturnAgreement> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
