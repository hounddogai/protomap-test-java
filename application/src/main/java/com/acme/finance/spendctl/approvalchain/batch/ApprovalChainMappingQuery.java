package com.acme.finance.spendctl.approvalchain.batch;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects approval chain mappings. Empty fields match all. */
public record ApprovalChainMappingQuery(String source, int minQuantity, List<String> statuses, int limit) {
    public boolean matches(ApprovalChainMapping item) {
        if (!"".equals(source) && !Text.normalize(item.getSource()).equals(Text.normalize(source))) {
            return false;
        }
        if (item.getQuantity() < minQuantity) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<ApprovalChainMapping> apply(List<ApprovalChainMapping> items) {
        List<ApprovalChainMapping> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
