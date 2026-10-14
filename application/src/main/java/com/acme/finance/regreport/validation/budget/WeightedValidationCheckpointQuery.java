package com.acme.finance.regreport.validation.budget;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects weighted validation checkpoints. Empty fields match all. */
public record WeightedValidationCheckpointQuery(String title, int minLimit, List<String> statuses, int limit) {
    public boolean matches(WeightedValidationCheckpoint item) {
        if (!"".equals(title) && !Text.normalize(item.getTitle()).equals(Text.normalize(title))) {
            return false;
        }
        if (item.getLimit() < minLimit) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<WeightedValidationCheckpoint> apply(List<WeightedValidationCheckpoint> items) {
        List<WeightedValidationCheckpoint> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
