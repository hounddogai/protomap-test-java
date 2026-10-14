package com.acme.finance.regreport.template.audit;

import com.acme.finance.regreport.statutoryreturn.draft.StatutoryReturnScore;
import com.acme.finance.regreport.statutoryreturn.draft.StatutoryReturnScorePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class TemplateAuditFromScoreBridge {
    private TemplateAuditFromScoreBridge() {}

    public static Map<String, Double> summarizeStatutoryReturnScoresForAudit(List<StatutoryReturnScore> items) {
        Map<String, Double> totals = new HashMap<>();
        for (StatutoryReturnScore item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<TemplateAudit> deriveTemplateAuditsFromScore(List<StatutoryReturnScore> items) {
        List<TemplateAudit> out = new ArrayList<>();
        for (StatutoryReturnScore item : items) {
            TemplateAudit derived = TemplateAudits.newTemplateAudit(item.getCode() + "-draft", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String summarizeTemplateAudit(TemplateAudit item) {
        return StatutoryReturnScorePolicies.classifyStatutoryReturnScore(item.weightedLoad());
    }
}
