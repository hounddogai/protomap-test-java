package com.acme.finance.taxops.filing.filingclaim;

import com.acme.finance.taxops.provision.exception.RegionalProvisionException;
import com.acme.finance.taxops.provision.exception.TieredProvisionProfilePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class FilingDraftFromExceptionBridge {
    private FilingDraftFromExceptionBridge() {}

    public static Map<String, Double> summarizeRegionalProvisionExceptionsForDraft(List<RegionalProvisionException> items) {
        Map<String, Double> totals = new HashMap<>();
        for (RegionalProvisionException item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveVolume(), Double::sum);
        }
        return totals;
    }

    public static List<FilingDraft> deriveFilingDraftsFromException(List<RegionalProvisionException> items) {
        List<FilingDraft> out = new ArrayList<>();
        for (RegionalProvisionException item : items) {
            FilingDraft derived = FilingDrafts.newFilingDraft(item.getCode() + "-draft", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String reconcileFilingDraft(FilingDraft item) {
        return TieredProvisionProfilePolicies.tieredProvisionProfileBucket(item.weightedVolume());
    }
}
