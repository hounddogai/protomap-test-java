package com.acme.finance.taxops.taxlot.preference;

import com.acme.finance.taxops.filing.filingclaim.FilingDraft;
import com.acme.finance.taxops.filing.filingclaim.RollingFilingClaimPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ScheduledTaxLotAuditFromDraftBridge {
    private ScheduledTaxLotAuditFromDraftBridge() {}

    public static Map<String, Double> summarizeFilingDraftsForAudit(List<FilingDraft> items) {
        Map<String, Double> totals = new HashMap<>();
        for (FilingDraft item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<ScheduledTaxLotAudit> deriveScheduledTaxLotAuditsFromDraft(List<FilingDraft> items) {
        List<ScheduledTaxLotAudit> out = new ArrayList<>();
        for (FilingDraft item : items) {
            ScheduledTaxLotAudit derived = ScheduledTaxLotAudits.newScheduledTaxLotAudit(item.getCode() + "-draft", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String classifyScheduledTaxLotAudit(ScheduledTaxLotAudit item) {
        return RollingFilingClaimPolicies.classifyRollingFilingClaim(item.weightedExposure());
    }
}
