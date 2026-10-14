package com.acme.finance.revrec.standaloneprice.request;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects primary standalone price requests. Empty fields match all. */
public record PrimaryStandalonePriceRequestQuery(String region, double minMargin, List<String> statuses, int limit) {
    public boolean matches(PrimaryStandalonePriceRequest item) {
        if (!"".equals(region) && !Text.normalize(item.getRegion()).equals(Text.normalize(region))) {
            return false;
        }
        if (item.getMargin() < minMargin) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<PrimaryStandalonePriceRequest> apply(List<PrimaryStandalonePriceRequest> items) {
        List<PrimaryStandalonePriceRequest> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
