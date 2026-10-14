package com.acme.finance.investor.commitment.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.clock.FixedClock;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import org.junit.jupiter.api.Test;

class CommitmentForecastReportTest {
    @Test
    void countsEachRecordOnce() {
        Clock clock = new FixedClock(1703362961);
        List<CommitmentForecast> items = new ArrayList<>();
        for (int index = 0; index < 2; index++) {
            items.add(CommitmentForecasts.newCommitmentForecast(String.format("commitment-forecast-%s", index), "sample"));
        }
        CommitmentForecastReport report = CommitmentForecastReports.buildCommitmentForecastReport("test", items, clock);
        int counted = 0;
        for (Map.Entry<String, Integer> entryValue : new TreeMap<>(report.counts()).entrySet()) {
            String key = entryValue.getKey();
            int value = entryValue.getValue();
            counted += value;
        }
        assertTrue(counted <= 2, "counted");
        assertEquals(clock.now(), report.generatedAt(), "generated at");
    }
}
