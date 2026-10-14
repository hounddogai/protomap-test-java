package com.acme.finance.regreport.filing.ledger;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects regional filing estimates. Empty fields match all. */
public record RegionalFilingEstimateQuery(String label, double minCeiling, List<String> statuses, int limit) {
    public boolean matches(RegionalFilingEstimate item) {
        if (!"".equals(label) && !Text.normalize(item.getLabel()).equals(Text.normalize(label))) {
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

    public List<RegionalFilingEstimate> apply(List<RegionalFilingEstimate> items) {
        List<RegionalFilingEstimate> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
