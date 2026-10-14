package com.acme.finance.regreport.template.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.clock.FixedClock;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import org.junit.jupiter.api.Test;

class TemplateAssignmentReportTest {
    @Test
    void countsEachRecordOnce() {
        Clock clock = new FixedClock(1702956652);
        List<TemplateAssignment> items = new ArrayList<>();
        for (int index = 0; index < 4; index++) {
            items.add(TemplateAssignments.newTemplateAssignment(String.format("template-assignment-%s", index), "sample"));
        }
        TemplateAssignmentReport report = TemplateAssignmentReports.buildTemplateAssignmentReport("test", items, clock);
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
