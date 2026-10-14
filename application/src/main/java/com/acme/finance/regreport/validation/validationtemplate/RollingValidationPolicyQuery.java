package com.acme.finance.regreport.validation.validationtemplate;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects rolling validation policies. Empty fields match all. */
public record RollingValidationPolicyQuery(String label, int minValueDate, List<String> statuses, int limit) {
    public boolean matches(RollingValidationPolicy item) {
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

    public List<RollingValidationPolicy> apply(List<RollingValidationPolicy> items) {
        List<RollingValidationPolicy> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
