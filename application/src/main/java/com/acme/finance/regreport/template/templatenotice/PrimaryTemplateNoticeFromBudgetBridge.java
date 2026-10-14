package com.acme.finance.regreport.template.templatenotice;

import com.acme.finance.regreport.filing.metric.FilingBudget;
import com.acme.finance.regreport.filing.metric.ScheduledFilingLedgerPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class PrimaryTemplateNoticeFromBudgetBridge {
    private PrimaryTemplateNoticeFromBudgetBridge() {}

    public static Map<String, Double> summarizeFilingBudgetsForNotice(List<FilingBudget> items) {
        Map<String, Double> totals = new HashMap<>();
        for (FilingBudget item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedValue(), Double::sum);
        }
        return totals;
    }

    public static List<PrimaryTemplateNotice> derivePrimaryTemplateNoticesFromBudget(List<FilingBudget> items) {
        List<PrimaryTemplateNotice> out = new ArrayList<>();
        for (FilingBudget item : items) {
            PrimaryTemplateNotice derived = PrimaryTemplateNotices.newPrimaryTemplateNotice(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String derivePrimaryTemplateNotice(PrimaryTemplateNotice item) {
        return ScheduledFilingLedgerPolicies.normalizeScheduledFilingLedgerCode(item.getCode());
    }
}
