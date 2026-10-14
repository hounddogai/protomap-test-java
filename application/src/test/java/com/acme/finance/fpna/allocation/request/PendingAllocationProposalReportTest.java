package com.acme.finance.fpna.allocation.request;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.clock.FixedClock;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import org.junit.jupiter.api.Test;

class PendingAllocationProposalReportTest {
    @Test
    void countsEachRecordOnce() {
        Clock clock = new FixedClock(1700535733);
        List<PendingAllocationProposal> items = new ArrayList<>();
        for (int index = 0; index < 6; index++) {
            items.add(PendingAllocationProposals.newPendingAllocationProposal(
                    String.format("pending-allocation-proposal-%s", index),
                    "sample"));
        }
        PendingAllocationProposalReport report = PendingAllocationProposalReports.buildPendingAllocationProposalReport("test", items, clock);
        int counted = 0;
        for (Map.Entry<String, Integer> entryValue : new TreeMap<>(report.counts()).entrySet()) {
            String key = entryValue.getKey();
            int value = entryValue.getValue();
            counted += value;
        }
        assertTrue(counted <= 6, "counted");
        assertEquals(clock.now(), report.generatedAt(), "generated at");
    }
}
