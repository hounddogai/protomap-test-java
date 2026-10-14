package com.acme.finance.regreport.template.rule;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects template batches. Empty fields match all. */
public record TemplateBatchQuery(String unit, int minQuantity, List<String> statuses, int limit) {
    public boolean matches(TemplateBatch item) {
        if (!"".equals(unit) && !Text.normalize(item.getUnit()).equals(Text.normalize(unit))) {
            return false;
        }
        if (item.getQuantity() < minQuantity) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<TemplateBatch> apply(List<TemplateBatch> items) {
        List<TemplateBatch> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
