package com.acme.finance.revrec.contract.contractagreement;

import com.acme.finance.revrec.deferral.audit.GlobalDeferralScore;
import com.acme.finance.revrec.deferral.audit.TieredDeferralSnapshotPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ContractPreferenceFromScoreBridge {
    private ContractPreferenceFromScoreBridge() {}

    public static Map<String, Double> summarizeGlobalDeferralScoresForPreference(List<GlobalDeferralScore> items) {
        Map<String, Double> totals = new HashMap<>();
        for (GlobalDeferralScore item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<ContractPreference> deriveContractPreferencesFromScore(List<GlobalDeferralScore> items) {
        List<ContractPreference> out = new ArrayList<>();
        for (GlobalDeferralScore item : items) {
            ContractPreference derived = ContractPreferences.newContractPreference(item.getCode() + "-plan", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String classifyContractPreference(ContractPreference item) {
        return TieredDeferralSnapshotPolicies.normalizeTieredDeferralSnapshotCode(item.getCode());
    }
}
