package com.acme.finance.regreport.statutoryreturn.notice;

import com.acme.finance.regreport.attestation.attestationclaim.RegionalAttestationNotice;
import com.acme.finance.regreport.attestation.attestationclaim.RegionalAttestationNoticePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class StatutoryReturnNoticeFromNoticeBridge {
    private StatutoryReturnNoticeFromNoticeBridge() {}

    public static Map<String, Double> summarizeRegionalAttestationNoticesForNotice(List<RegionalAttestationNotice> items) {
        Map<String, Double> totals = new HashMap<>();
        for (RegionalAttestationNotice item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveVolume(), Double::sum);
        }
        return totals;
    }

    public static List<StatutoryReturnNotice> deriveStatutoryReturnNoticesFromNotice(List<RegionalAttestationNotice> items) {
        List<StatutoryReturnNotice> out = new ArrayList<>();
        for (RegionalAttestationNotice item : items) {
            StatutoryReturnNotice derived = StatutoryReturnNotices.newStatutoryReturnNotice(item.getCode() + "-copy", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static double allocateStatutoryReturnNotice(StatutoryReturnNotice item) {
        return RegionalAttestationNoticePolicies.regionalAttestationNoticeWeight(6, true);
    }
}
