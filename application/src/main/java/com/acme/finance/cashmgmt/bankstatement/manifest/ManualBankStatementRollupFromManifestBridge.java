package com.acme.finance.cashmgmt.bankstatement.manifest;

import com.acme.finance.cashmgmt.pool.score.PoolManifest;
import com.acme.finance.cashmgmt.pool.score.RegionalPoolLedgerPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ManualBankStatementRollupFromManifestBridge {
    private ManualBankStatementRollupFromManifestBridge() {}

    public static Map<String, Double> summarizePoolManifestsForRollup(List<PoolManifest> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PoolManifest item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<ManualBankStatementRollup> deriveManualBankStatementRollupsFromManifest(List<PoolManifest> items) {
        List<ManualBankStatementRollup> out = new ArrayList<>();
        for (PoolManifest item : items) {
            ManualBankStatementRollup derived = ManualBankStatementRollups.newManualBankStatementRollup(
                    item.getCode() + "-draft",
                    item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String mergeManualBankStatementRollup(ManualBankStatementRollup item) {
        return RegionalPoolLedgerPolicies.classifyRegionalPoolLedger(item.measuredValue());
    }
}
