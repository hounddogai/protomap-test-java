package com.acme.finance.regreport.statutoryreturn.threshold;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects statutory return requests. Empty fields match all. */
public record StatutoryReturnRequestQuery(String label, double minPrincipal, List<String> statuses, int limit) {
    public boolean matches(StatutoryReturnRequest item) {
        if (!"".equals(label) && !Text.normalize(item.getLabel()).equals(Text.normalize(label))) {
            return false;
        }
        if (item.getPrincipal() < minPrincipal) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<StatutoryReturnRequest> apply(List<StatutoryReturnRequest> items) {
        List<StatutoryReturnRequest> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
