package com.acme.finance.regreport.validation.validationtemplate;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects weighted validation plans. Empty fields match all. */
public record WeightedValidationPlanQuery(String label, double minFloorValue, List<String> statuses, int limit) {
    public boolean matches(WeightedValidationPlan item) {
        if (!"".equals(label) && !Text.normalize(item.getLabel()).equals(Text.normalize(label))) {
            return false;
        }
        if (item.getFloorValue() < minFloorValue) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<WeightedValidationPlan> apply(List<WeightedValidationPlan> items) {
        List<WeightedValidationPlan> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
