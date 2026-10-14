package com.acme.finance.spendctl.approvalchain.assignment;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects approval chain notices. Empty fields match all. */
public record ApprovalChainNoticeQuery(String segment, double minExposure, List<String> statuses, int limit) {
    public boolean matches(ApprovalChainNotice item) {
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

    public List<ApprovalChainNotice> apply(List<ApprovalChainNotice> items) {
        List<ApprovalChainNotice> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
