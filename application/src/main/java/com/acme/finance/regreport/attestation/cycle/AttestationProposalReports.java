package com.acme.finance.regreport.attestation.cycle;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class AttestationProposalReports {
    private AttestationProposalReports() {}

    public static AttestationProposalReport buildAttestationProposalReport(String title, List<AttestationProposal> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (AttestationProposal item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.effectiveVolume(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new AttestationProposalReport(title, totals, counts, clock.now());
    }
}
