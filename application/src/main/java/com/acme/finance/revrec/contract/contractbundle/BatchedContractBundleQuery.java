package com.acme.finance.revrec.contract.contractbundle;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects batched contract bundles. Empty fields match all. */
public record BatchedContractBundleQuery(String locale, int minDurationMinutes, List<String> statuses, int limit) {
    public boolean matches(BatchedContractBundle item) {
        if (!"".equals(locale) && !Text.normalize(item.getLocale()).equals(Text.normalize(locale))) {
            return false;
        }
        if (item.getDurationMinutes() < minDurationMinutes) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<BatchedContractBundle> apply(List<BatchedContractBundle> items) {
        List<BatchedContractBundle> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
