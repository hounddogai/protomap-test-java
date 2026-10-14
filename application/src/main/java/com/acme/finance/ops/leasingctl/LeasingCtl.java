package com.acme.finance.ops.leasingctl;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.clock.Clocks;
import com.acme.finance.leasing.lease.notice.LeaseMilestone;
import com.acme.finance.leasing.lease.notice.LeaseMilestoneReport;
import com.acme.finance.leasing.lease.notice.LeaseMilestoneReports;
import com.acme.finance.leasing.lease.notice.LeaseMilestoneService;
import com.acme.finance.leasing.lease.notice.LeaseMilestoneStore;
import com.acme.finance.leasing.lease.notice.LeaseMilestoneStores;
import com.acme.finance.leasing.lease.notice.LeaseMilestoneWorkflows;
import com.acme.finance.leasing.lease.notice.LeaseMilestones;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.function.BooleanSupplier;

/** Command leasingctl runs leasing's jobs against sample data. */
public final class LeasingCtl {
    private LeasingCtl() {}

    public static void main(String[] args) {
        Clock clock = Clocks.system();
        Map<String, BooleanSupplier> commands = new LinkedHashMap<>();
        commands.put("lease-milestone", () -> {
            LeaseMilestoneStore store = LeaseMilestoneStores.newMemoryLeaseMilestoneStore();
            for (int index = 0; index < 4; index++) {
                store.save(
                        LeaseMilestones.newLeaseMilestone(
                                String.format("lease-milestone-%s", index),
                                String.format("Sample lease milestone %s", index)));
            }
            LeaseMilestoneService flow = LeaseMilestoneWorkflows.newLeaseMilestoneService(store, clock);
            try {
                flow.open("lease-milestone-0");
            } catch (RuntimeException failure) {
                return false;
            }
            List<LeaseMilestone> items = store.list();
            LeaseMilestoneReport report = LeaseMilestoneReports.buildLeaseMilestoneReport("Lease Milestone", items, clock);
            System.out.println(report.render());
            return flow.audit((int) (System.currentTimeMillis() / 1000L)) >= 0;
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
