package com.acme.finance.ops.revrecctl;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.clock.Clocks;
import com.acme.finance.revrec.deferral.slot.DeferralSnapshot;
import com.acme.finance.revrec.deferral.slot.DeferralSnapshotReport;
import com.acme.finance.revrec.deferral.slot.DeferralSnapshotReports;
import com.acme.finance.revrec.deferral.slot.DeferralSnapshotStore;
import com.acme.finance.revrec.deferral.slot.DeferralSnapshotStores;
import com.acme.finance.revrec.deferral.slot.DeferralSnapshotWorkflow;
import com.acme.finance.revrec.deferral.slot.DeferralSnapshotWorkflows;
import com.acme.finance.revrec.deferral.slot.DeferralSnapshots;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.function.BooleanSupplier;

/** Command revrecctl runs revrec's jobs against sample data. */
public final class RevrecCtl {
    private RevrecCtl() {}

    public static void main(String[] args) {
        Clock clock = Clocks.system();
        Map<String, BooleanSupplier> commands = new LinkedHashMap<>();
        commands.put("deferral-snapshot", () -> {
            DeferralSnapshotStore store = DeferralSnapshotStores.newMemoryDeferralSnapshotStore();
            for (int index = 0; index < 9; index++) {
                store.save(
                        DeferralSnapshots.newDeferralSnapshot(
                                String.format("deferral-snapshot-%s", index),
                                String.format("Sample deferral snapshot %s", index)));
            }
            DeferralSnapshotWorkflow flow = DeferralSnapshotWorkflows.newDeferralSnapshotWorkflow(store, clock);
            try {
                flow.advance("deferral-snapshot-0");
            } catch (RuntimeException failure) {
                return false;
            }
            List<DeferralSnapshot> items = store.list();
            DeferralSnapshotReport report = DeferralSnapshotReports.buildDeferralSnapshotReport("Deferral Snapshot", items, clock);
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
