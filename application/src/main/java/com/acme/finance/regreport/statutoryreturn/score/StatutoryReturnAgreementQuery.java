package com.acme.finance.regreport.statutoryreturn.score;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects statutory return agreements. Empty fields match all. */
public record StatutoryReturnAgreementQuery(String category, double minDiscount, List<String> statuses, int limit) {
    public boolean matches(StatutoryReturnAgreement item) {
        if (!"".equals(category) && !Text.normalize(item.getCategory()).equals(Text.normalize(category))) {
            return false;
        }
        if (item.getDiscount() < minDiscount) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<StatutoryReturnAgreement> apply(List<StatutoryReturnAgreement> items) {
        List<StatutoryReturnAgreement> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
