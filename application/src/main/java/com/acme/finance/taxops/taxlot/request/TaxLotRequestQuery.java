package com.acme.finance.taxops.taxlot.request;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects tax lot requests. Empty fields match all. */
public record TaxLotRequestQuery(String name, double minDiscount, List<String> statuses, int limit) {
    public boolean matches(TaxLotRequest item) {
        if (!"".equals(name) && !Text.normalize(item.getName()).equals(Text.normalize(name))) {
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

    public List<TaxLotRequest> apply(List<TaxLotRequest> items) {
        List<TaxLotRequest> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
