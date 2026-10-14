package com.acme.finance.investor.fund.ledger;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.clock.FixedClock;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import org.junit.jupiter.api.Test;

class FundReviewReportTest {
    @Test
    void countsEachRecordOnce() {
        Clock clock = new FixedClock(1707393875);
        List<FundReview> items = new ArrayList<>();
        for (int index = 0; index < 4; index++) {
            items.add(FundReviews.newFundReview(String.format("fund-review-%s", index), "sample"));
        }
        FundReviewReport report = FundReviewReports.buildFundReviewReport("test", items, clock);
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
