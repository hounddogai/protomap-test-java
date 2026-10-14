package com.acme.finance.regreport.filing.filingsummary;

import com.acme.finance.regreport.filing.profile.FilingProfile;
import com.acme.finance.regreport.filing.profile.FilingProfilePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class StrictFilingNoticeFromProfileBridge {
    private StrictFilingNoticeFromProfileBridge() {}

    public static Map<String, Double> summarizeFilingProfilesForNotice(List<FilingProfile> items) {
        Map<String, Double> totals = new HashMap<>();
        for (FilingProfile item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<StrictFilingNotice> deriveStrictFilingNoticesFromProfile(List<FilingProfile> items) {
        List<StrictFilingNotice> out = new ArrayList<>();
        for (FilingProfile item : items) {
            StrictFilingNotice derived = StrictFilingNotices.newStrictFilingNotice(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String mergeStrictFilingNotice(StrictFilingNotice item) {
        return FilingProfilePolicies.filingProfileBucket(item.netVolume());
    }
}
