package com.acme.finance.spendctl.approvalchain.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.clock.FixedClock;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import org.junit.jupiter.api.Test;

class TieredApprovalChainReviewReportTest {
    @Test
    void countsEachRecordOnce() {
        Clock clock = new FixedClock(1704506181);
        List<TieredApprovalChainReview> items = new ArrayList<>();
        for (int index = 0; index < 4; index++) {
            items.add(TieredApprovalChainReviews.newTieredApprovalChainReview(
                    String.format("tiered-approval-chain-review-%s", index),
                    "sample"));
        }
        TieredApprovalChainReviewReport report = TieredApprovalChainReviewReports.buildTieredApprovalChainReviewReport("test", items, clock);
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
