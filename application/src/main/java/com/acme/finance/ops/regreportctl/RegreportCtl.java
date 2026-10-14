package com.acme.finance.ops.regreportctl;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.clock.Clocks;
import com.acme.finance.kit.flags.Flags;
import com.acme.finance.regreport.filing.quota.FilingTier;
import com.acme.finance.regreport.filing.quota.FilingTierDesk;
import com.acme.finance.regreport.filing.quota.FilingTierReport;
import com.acme.finance.regreport.filing.quota.FilingTierReports;
import com.acme.finance.regreport.filing.quota.FilingTierStore;
import com.acme.finance.regreport.filing.quota.FilingTierStores;
import com.acme.finance.regreport.filing.quota.FilingTierWorkflows;
import com.acme.finance.regreport.filing.quota.FilingTiers;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.function.BooleanSupplier;

/** Command regreportctl runs regreport's jobs against sample data. */
public final class RegreportCtl {
    private RegreportCtl() {}

    public static void main(String[] args) {
        Clock clock = Clocks.system();
        Map<String, BooleanSupplier> commands = new LinkedHashMap<>();
        commands.put("filing-tier", () -> {
            FilingTierStore store = FilingTierStores.newMemoryFilingTierStore();
            for (int index = 0; index < 4; index++) {
                store.save(
                        FilingTiers.newFilingTier(
                                String.format("filing-tier-%s", index),
                                String.format("Sample filing tier %s", index)));
            }
            FilingTierDesk flow = FilingTierWorkflows.newFilingTierDesk(store, clock, Flags.newRegistry());
            try {
                flow.start("filing-tier-0");
            } catch (RuntimeException failure) {
                return false;
            }
            List<FilingTier> items = store.list();
            FilingTierReport report = FilingTierReports.buildFilingTierReport("Filing Tier", items, clock);
            System.out.println(report.render());
            return flow.reviewStale((int) (System.currentTimeMillis() / 1000L)) >= 0;
        });
        int failed = 0;
        for (Map.Entry<String, BooleanSupplier> entryValue : new TreeMap<>(commands).entrySet()) {
            String name = entryValue.getKey();
            BooleanSupplier command = entryValue.getValue();
            if (!command.getAsBoolean()) {
                System.out.println(String.format("%s failed", name));
                failed++;
            }
        }
        if (failed > 0) {
            System.exit(1);
        }
    }
}
