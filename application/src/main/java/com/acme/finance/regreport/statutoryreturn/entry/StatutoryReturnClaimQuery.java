package com.acme.finance.regreport.statutoryreturn.entry;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects statutory return claims. Empty fields match all. */
public record StatutoryReturnClaimQuery(String source, double minInterestRate, List<String> statuses, int limit) {
    public boolean matches(StatutoryReturnClaim item) {
        if (!"".equals(source) && !Text.normalize(item.getSource()).equals(Text.normalize(source))) {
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

    public List<StatutoryReturnClaim> apply(List<StatutoryReturnClaim> items) {
        List<StatutoryReturnClaim> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
