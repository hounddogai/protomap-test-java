package com.acme.finance.regreport.validation.policy;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects batched validation thresholds. Empty fields match all. */
public record BatchedValidationThresholdQuery(String title, double minInterestRate, List<String> statuses, int limit) {
    public boolean matches(BatchedValidationThreshold item) {
        if (!"".equals(title) && !Text.normalize(item.getTitle()).equals(Text.normalize(title))) {
            return false;
        }
        if (item.getInterestRate() < minInterestRate) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<BatchedValidationThreshold> apply(List<BatchedValidationThreshold> items) {
        List<BatchedValidationThreshold> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
