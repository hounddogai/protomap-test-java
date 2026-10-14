package com.acme.finance.fpna.headcountplan.baseline;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects headcount plan proposals. Empty fields match all. */
public record HeadcountPlanProposalQuery(String unit, int minTenorDays, List<String> statuses, int limit) {
    public boolean matches(HeadcountPlanProposal item) {
        if (!"".equals(unit) && !Text.normalize(item.getUnit()).equals(Text.normalize(unit))) {
            return false;
        }
        if (item.getTenorDays() < minTenorDays) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<HeadcountPlanProposal> apply(List<HeadcountPlanProposal> items) {
        List<HeadcountPlanProposal> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
