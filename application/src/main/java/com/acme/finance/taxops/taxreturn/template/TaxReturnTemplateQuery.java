package com.acme.finance.taxops.taxreturn.template;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects tax return templates. Empty fields match all. */
public record TaxReturnTemplateQuery(String title, int minSequence, List<String> statuses, int limit) {
    public boolean matches(TaxReturnTemplate item) {
        if (!"".equals(title) && !Text.normalize(item.getTitle()).equals(Text.normalize(title))) {
            return false;
        }
        if (item.getSequence() < minSequence) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<TaxReturnTemplate> apply(List<TaxReturnTemplate> items) {
        List<TaxReturnTemplate> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
