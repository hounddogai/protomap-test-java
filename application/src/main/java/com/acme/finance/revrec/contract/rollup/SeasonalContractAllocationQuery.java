package com.acme.finance.revrec.contract.rollup;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects seasonal contract allocations. Empty fields match all. */
public record SeasonalContractAllocationQuery(
        String segment,
        double minApprovalLimit,
        List<String> statuses,
        int limit) {
    public boolean matches(SeasonalContractAllocation item) {
        if (!"".equals(segment) && !Text.normalize(item.getSegment()).equals(Text.normalize(segment))) {
            return false;
        }
        if (item.getApprovalLimit() < minApprovalLimit) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<SeasonalContractAllocation> apply(List<SeasonalContractAllocation> items) {
        List<SeasonalContractAllocation> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
