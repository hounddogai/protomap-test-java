package com.acme.finance.regreport.attestation.slot;

import com.acme.finance.regreport.statutoryreturn.notice.StatutoryReturnEntryPolicies;
import com.acme.finance.regreport.statutoryreturn.notice.StatutoryReturnNotice;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class RollingAttestationOverrideFromNoticeBridge {
    private RollingAttestationOverrideFromNoticeBridge() {}

    public static Map<String, Double> summarizeStatutoryReturnNoticesForOverride(List<StatutoryReturnNotice> items) {
        Map<String, Double> totals = new HashMap<>();
        for (StatutoryReturnNotice item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveVolume(), Double::sum);
        }
        return totals;
    }

    public static List<RollingAttestationOverride> deriveRollingAttestationOverridesFromNotice(List<StatutoryReturnNotice> items) {
        List<RollingAttestationOverride> out = new ArrayList<>();
        for (StatutoryReturnNotice item : items) {
            RollingAttestationOverride derived = RollingAttestationOverrides.newRollingAttestationOverride(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String estimateRollingAttestationOverride(RollingAttestationOverride item) {
        return StatutoryReturnEntryPolicies.classifyStatutoryReturnEntry(item.weightedVolume());
    }
}
