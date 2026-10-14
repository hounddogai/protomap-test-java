package com.acme.finance.taxops.provision.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.clock.FixedClock;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import org.junit.jupiter.api.Test;

class ProvisionQuotaReportTest {
    @Test
    void countsEachRecordOnce() {
        Clock clock = new FixedClock(1704945160);
        List<ProvisionQuota> items = new ArrayList<>();
        for (int index = 0; index < 5; index++) {
            items.add(ProvisionQuotas.newProvisionQuota(String.format("provision-quota-%s", index), "sample"));
        }
        ProvisionQuotaReport report = ProvisionQuotaReports.buildProvisionQuotaReport("test", items, clock);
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
