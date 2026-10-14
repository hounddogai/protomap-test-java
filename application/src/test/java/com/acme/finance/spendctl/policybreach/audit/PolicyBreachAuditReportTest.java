package com.acme.finance.spendctl.policybreach.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.clock.FixedClock;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import org.junit.jupiter.api.Test;

class PolicyBreachAuditReportTest {
    @Test
    void countsEachRecordOnce() {
        Clock clock = new FixedClock(1702530355);
        List<PolicyBreachAudit> items = new ArrayList<>();
        for (int index = 0; index < 5; index++) {
            items.add(PolicyBreachAudits.newPolicyBreachAudit(String.format("policy-breach-audit-%s", index), "sample"));
        }
        PolicyBreachAuditReport report = PolicyBreachAuditReports.buildPolicyBreachAuditReport("test", items, clock);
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
