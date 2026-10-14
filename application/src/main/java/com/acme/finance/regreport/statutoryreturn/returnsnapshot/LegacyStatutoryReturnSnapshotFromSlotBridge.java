package com.acme.finance.regreport.statutoryreturn.returnsnapshot;

import com.acme.finance.regreport.attestation.slot.AttestationSlot;
import com.acme.finance.regreport.attestation.slot.AttestationSlotPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class LegacyStatutoryReturnSnapshotFromSlotBridge {
    private LegacyStatutoryReturnSnapshotFromSlotBridge() {}

    public static Map<String, Double> summarizeAttestationSlotsForSnapshot(List<AttestationSlot> items) {
        Map<String, Double> totals = new HashMap<>();
        for (AttestationSlot item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<LegacyStatutoryReturnSnapshot> deriveLegacyStatutoryReturnSnapshotsFromSlot(List<AttestationSlot> items) {
        List<LegacyStatutoryReturnSnapshot> out = new ArrayList<>();
        for (AttestationSlot item : items) {
            LegacyStatutoryReturnSnapshot derived = LegacyStatutoryReturnSnapshots.newLegacyStatutoryReturnSnapshot(
                    item.getCode() + "-next",
                    item.label());
            out.add(derived);
        }
        return out;
    }

    public static String reconcileLegacyStatutoryReturnSnapshot(LegacyStatutoryReturnSnapshot item) {
        return AttestationSlotPolicies.classifyAttestationSlot(item.netVolume());
    }
}
