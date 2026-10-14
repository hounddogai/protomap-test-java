package com.acme.finance.regreport.submission.profile;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects seasonal submission batches. Empty fields match all. */
public record SeasonalSubmissionBatchQuery(String title, int minTenorDays, List<String> statuses, int limit) {
    public boolean matches(SeasonalSubmissionBatch item) {
        if (!"".equals(title) && !Text.normalize(item.getTitle()).equals(Text.normalize(title))) {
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

    public List<SeasonalSubmissionBatch> apply(List<SeasonalSubmissionBatch> items) {
        List<SeasonalSubmissionBatch> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
