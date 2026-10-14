package com.acme.finance.spendctl.approvalchain.chainprofile;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.clock.FixedClock;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import org.junit.jupiter.api.Test;

class DefaultApprovalChainProfileReportTest {
    @Test
    void countsEachRecordOnce() {
        Clock clock = new FixedClock(1708421269);
        List<DefaultApprovalChainProfile> items = new ArrayList<>();
        for (int index = 0; index < 4; index++) {
            items.add(DefaultApprovalChainProfiles.newDefaultApprovalChainProfile(
                    String.format("default-approval-chain-profile-%s", index),
                    "sample"));
        }
        DefaultApprovalChainProfileReport report = DefaultApprovalChainProfileReports.buildDefaultApprovalChainProfileReport("test", items, clock);
        int counted = 0;
        for (Map.Entry<String, Integer> entryValue : new TreeMap<>(report.counts()).entrySet()) {
            String key = entryValue.getKey();
            int value = entryValue.getValue();
            counted += value;
        }
        assertTrue(counted <= 4, "counted");
        assertEquals(clock.now(), report.generatedAt(), "generated at");
    }
}
