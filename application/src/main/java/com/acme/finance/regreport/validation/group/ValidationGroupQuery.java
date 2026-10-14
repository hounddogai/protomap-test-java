package com.acme.finance.regreport.validation.group;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects validation groups. Empty fields match all. */
public record ValidationGroupQuery(String name, double minCeiling, List<String> statuses, int limit) {
    public boolean matches(ValidationGroup item) {
        if (!"".equals(name) && !Text.normalize(item.getName()).equals(Text.normalize(name))) {
            return false;
        }
        if (item.getCeiling() < minCeiling) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<ValidationGroup> apply(List<ValidationGroup> items) {
        List<ValidationGroup> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
