package com.acme.finance.taxops.withholding.proposal;

import com.acme.finance.taxops.filing.threshold.FilingBaselinePolicies;
import com.acme.finance.taxops.filing.threshold.FilingRule;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class WithholdingNoticeFromRuleBridge {
    private WithholdingNoticeFromRuleBridge() {}

    public static Map<String, Double> summarizeFilingRulesForNotice(List<FilingRule> items) {
        Map<String, Double> totals = new HashMap<>();
        for (FilingRule item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<WithholdingNotice> deriveWithholdingNoticesFromRule(List<FilingRule> items) {
        List<WithholdingNotice> out = new ArrayList<>();
        for (FilingRule item : items) {
            WithholdingNotice derived = WithholdingNotices.newWithholdingNotice(item.getCode() + "-draft", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String settleWithholdingNotice(WithholdingNotice item) {
        return FilingBaselinePolicies.filingBaselineBucket(item.measuredValue());
    }
}
