package com.acme.finance.regreport.validation.validationmapping;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects scheduled validation mappings. Empty fields match all. */
public record ScheduledValidationMappingQuery(String label, int minValueDate, List<String> statuses, int limit) {
    public boolean matches(ScheduledValidationMapping item) {
        if (!"".equals(label) && !Text.normalize(item.getLabel()).equals(Text.normalize(label))) {
            return false;
        }
        if (item.getValueDate() < minValueDate) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<ScheduledValidationMapping> apply(List<ScheduledValidationMapping> items) {
        List<ScheduledValidationMapping> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
