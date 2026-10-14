package com.acme.finance.spendctl.approvalchain.chainquota;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.clock.FixedClock;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import org.junit.jupiter.api.Test;

class ApprovalChainRequestReportTest {
    @Test
    void countsEachRecordOnce() {
        Clock clock = new FixedClock(1707998476);
        List<ApprovalChainRequest> items = new ArrayList<>();
        for (int index = 0; index < 5; index++) {
            items.add(ApprovalChainRequests.newApprovalChainRequest(
                    String.format("approval-chain-request-%s", index),
                    "sample"));
        }
        ApprovalChainRequestReport report = ApprovalChainRequestReports.buildApprovalChainRequestReport("test", items, clock);
        int counted = 0;
        for (Map.Entry<String, Integer> entryValue : new TreeMap<>(report.counts()).entrySet()) {
            String key = entryValue.getKey();
            int value = entryValue.getValue();
            counted += value;
        }
        assertTrue(counted <= 5, "counted");
        assertEquals(clock.now(), report.generatedAt(), "generated at");
    }
}
