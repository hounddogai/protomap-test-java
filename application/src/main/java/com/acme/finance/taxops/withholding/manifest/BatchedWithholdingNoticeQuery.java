package com.acme.finance.taxops.withholding.manifest;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects batched withholding notices. Empty fields match all. */
public record BatchedWithholdingNoticeQuery(String source, double minMargin, List<String> statuses, int limit) {
    public boolean matches(BatchedWithholdingNotice item) {
        if (!"".equals(source) && !Text.normalize(item.getSource()).equals(Text.normalize(source))) {
            return false;
        }
        if (item.getMargin() < minMargin) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<BatchedWithholdingNotice> apply(List<BatchedWithholdingNotice> items) {
        List<BatchedWithholdingNotice> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
