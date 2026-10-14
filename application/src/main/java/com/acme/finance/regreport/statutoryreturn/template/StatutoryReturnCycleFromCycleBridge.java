package com.acme.finance.regreport.statutoryreturn.template;

import com.acme.finance.regreport.attestation.target.AttestationCycle;
import com.acme.finance.regreport.attestation.target.AttestationEntryPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class StatutoryReturnCycleFromCycleBridge {
    private StatutoryReturnCycleFromCycleBridge() {}

    public static Map<String, Double> summarizeAttestationCyclesForCycle(List<AttestationCycle> items) {
        Map<String, Double> totals = new HashMap<>();
        for (AttestationCycle item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<StatutoryReturnCycle> deriveStatutoryReturnCyclesFromCycle(List<AttestationCycle> items) {
        List<StatutoryReturnCycle> out = new ArrayList<>();
        for (AttestationCycle item : items) {
            StatutoryReturnCycle derived = StatutoryReturnCycles.newStatutoryReturnCycle(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String deriveStatutoryReturnCycle(StatutoryReturnCycle item) {
        return AttestationEntryPolicies.normalizeAttestationEntryCode(item.getCode());
    }
}
