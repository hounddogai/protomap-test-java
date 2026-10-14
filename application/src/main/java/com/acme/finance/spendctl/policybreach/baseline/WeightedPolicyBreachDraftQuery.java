package com.acme.finance.spendctl.policybreach.baseline;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects weighted policy breach drafts. Empty fields match all. */
public record WeightedPolicyBreachDraftQuery(String segment, double minExposure, List<String> statuses, int limit) {
    public boolean matches(WeightedPolicyBreachDraft item) {
        if (!"".equals(segment) && !Text.normalize(item.getSegment()).equals(Text.normalize(segment))) {
            return false;
        }
        if (item.getExposure() < minExposure) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<WeightedPolicyBreachDraft> apply(List<WeightedPolicyBreachDraft> items) {
        List<WeightedPolicyBreachDraft> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
