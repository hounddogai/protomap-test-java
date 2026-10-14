package com.acme.finance.regreport.submission.request;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects manual submission exceptions. Empty fields match all. */
public record ManualSubmissionExceptionQuery(String unit, double minRate, List<String> statuses, int limit) {
    public boolean matches(ManualSubmissionException item) {
        if (!"".equals(unit) && !Text.normalize(item.getUnit()).equals(Text.normalize(unit))) {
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

    public List<ManualSubmissionException> apply(List<ManualSubmissionException> items) {
        List<ManualSubmissionException> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
