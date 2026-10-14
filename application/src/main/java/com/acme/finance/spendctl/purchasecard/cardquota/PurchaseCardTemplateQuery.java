package com.acme.finance.spendctl.purchasecard.cardquota;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects purchase card templates. Empty fields match all. */
public record PurchaseCardTemplateQuery(String country, int minVersion, List<String> statuses, int limit) {
    public boolean matches(PurchaseCardTemplate item) {
        if (!"".equals(country) && !Text.normalize(item.getCountry()).equals(Text.normalize(country))) {
            return false;
        }
        if (item.getVersion() < minVersion) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<PurchaseCardTemplate> apply(List<PurchaseCardTemplate> items) {
        List<PurchaseCardTemplate> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
