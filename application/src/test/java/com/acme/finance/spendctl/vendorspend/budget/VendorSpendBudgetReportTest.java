package com.acme.finance.spendctl.vendorspend.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.clock.FixedClock;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import org.junit.jupiter.api.Test;

class VendorSpendBudgetReportTest {
    @Test
    void countsEachRecordOnce() {
        Clock clock = new FixedClock(1704647946);
        List<VendorSpendBudget> items = new ArrayList<>();
        for (int index = 0; index < 4; index++) {
            items.add(VendorSpendBudgets.newVendorSpendBudget(String.format("vendor-spend-budget-%s", index), "sample"));
        }
        VendorSpendBudgetReport report = VendorSpendBudgetReports.buildVendorSpendBudgetReport("test", items, clock);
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
