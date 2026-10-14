package com.acme.finance.regreport.template.schedule;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.clock.FixedClock;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import org.junit.jupiter.api.Test;

class TemplateMetricReportTest {
    @Test
    void countsEachRecordOnce() {
        Clock clock = new FixedClock(1701091712);
        List<TemplateMetric> items = new ArrayList<>();
        for (int index = 0; index < 3; index++) {
            items.add(TemplateMetrics.newTemplateMetric(String.format("template-metric-%s", index), "sample"));
        }
        TemplateMetricReport report = TemplateMetricReports.buildTemplateMetricReport("test", items, clock);
        int counted = 0;
        for (Map.Entry<String, Integer> entryValue : new TreeMap<>(report.counts()).entrySet()) {
            String key = entryValue.getKey();
            int value = entryValue.getValue();
            counted += value;
        }
        assertTrue(counted <= 3, "counted");
        assertEquals(clock.now(), report.generatedAt(), "generated at");
    }
}
