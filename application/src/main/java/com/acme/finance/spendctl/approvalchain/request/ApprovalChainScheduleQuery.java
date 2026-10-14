package com.acme.finance.spendctl.approvalchain.request;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects approval chain schedules. Empty fields match all. */
public record ApprovalChainScheduleQuery(String title, double minRate, List<String> statuses, int limit) {
    public boolean matches(ApprovalChainSchedule item) {
        if (!"".equals(title) && !Text.normalize(item.getTitle()).equals(Text.normalize(title))) {
            return false;
        }
        if (item.getRate() < minRate) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<ApprovalChainSchedule> apply(List<ApprovalChainSchedule> items) {
        List<ApprovalChainSchedule> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
