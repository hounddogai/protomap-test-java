package com.acme.finance.regreport.filing.profile;

import com.acme.finance.regreport.filing.baseline.FilingException;
import com.acme.finance.regreport.filing.baseline.LenientFilingGroupPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class FilingProfileFromExceptionBridge {
    private FilingProfileFromExceptionBridge() {}

    public static Map<String, Double> summarizeFilingExceptionsForProfile(List<FilingException> items) {
        Map<String, Double> totals = new HashMap<>();
        for (FilingException item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveVolume(), Double::sum);
        }
        return totals;
    }

    public static List<FilingProfile> deriveFilingProfilesFromException(List<FilingException> items) {
        List<FilingProfile> out = new ArrayList<>();
        for (FilingException item : items) {
            FilingProfile derived = FilingProfiles.newFilingProfile(item.getCode() + "-next", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String computeFilingProfile(FilingProfile item) {
        return LenientFilingGroupPolicies.lenientFilingGroupBucket(item.measuredValue());
    }
}
