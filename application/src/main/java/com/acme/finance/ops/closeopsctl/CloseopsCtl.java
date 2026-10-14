package com.acme.finance.ops.closeopsctl;

import com.acme.finance.closeops.journal.policy.RegionalJournalLedger;
import com.acme.finance.closeops.journal.policy.RegionalJournalLedgerReport;
import com.acme.finance.closeops.journal.policy.RegionalJournalLedgerReports;
import com.acme.finance.closeops.journal.policy.RegionalJournalLedgerStore;
import com.acme.finance.closeops.journal.policy.RegionalJournalLedgerStores;
import com.acme.finance.closeops.journal.policy.RegionalJournalLedgerWorkflow;
import com.acme.finance.closeops.journal.policy.RegionalJournalLedgerWorkflows;
import com.acme.finance.closeops.journal.policy.RegionalJournalLedgers;
import com.acme.finance.closeops.periodclose.rollup.PeriodCloseTemplate;
import com.acme.finance.closeops.periodclose.rollup.PeriodCloseTemplateDesk;
import com.acme.finance.closeops.periodclose.rollup.PeriodCloseTemplateReport;
import com.acme.finance.closeops.periodclose.rollup.PeriodCloseTemplateReports;
import com.acme.finance.closeops.periodclose.rollup.PeriodCloseTemplateStore;
import com.acme.finance.closeops.periodclose.rollup.PeriodCloseTemplateStores;
import com.acme.finance.closeops.periodclose.rollup.PeriodCloseTemplateWorkflows;
import com.acme.finance.closeops.periodclose.rollup.PeriodCloseTemplates;
import com.acme.finance.closeops.reconciliation.milestone.ReconciliationMilestone;
import com.acme.finance.closeops.reconciliation.milestone.ReconciliationMilestoneReport;
import com.acme.finance.closeops.reconciliation.milestone.ReconciliationMilestoneReports;
import com.acme.finance.closeops.reconciliation.milestone.ReconciliationMilestoneStore;
import com.acme.finance.closeops.reconciliation.milestone.ReconciliationMilestoneStores;
import com.acme.finance.closeops.reconciliation.milestone.ReconciliationMilestoneWorkflow;
import com.acme.finance.closeops.reconciliation.milestone.ReconciliationMilestoneWorkflows;
import com.acme.finance.closeops.reconciliation.milestone.ReconciliationMilestones;
import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.clock.Clocks;
import com.acme.finance.kit.flags.Flags;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.function.BooleanSupplier;

/** Command closeopsctl runs closeops's jobs against sample data. */
public final class CloseopsCtl {
    private CloseopsCtl() {}

    public static void main(String[] args) {
        Clock clock = Clocks.system();
        Map<String, BooleanSupplier> commands = new LinkedHashMap<>();
        commands.put("period-close-template", () -> {
            PeriodCloseTemplateStore store = PeriodCloseTemplateStores.newMemoryPeriodCloseTemplateStore();
            for (int index = 0; index < 11; index++) {
                store.save(
                        PeriodCloseTemplates.newPeriodCloseTemplate(
                                String.format("period-close-template-%s", index),
                                String.format("Sample period close template %s", index)));
            }
            PeriodCloseTemplateDesk flow = PeriodCloseTemplateWorkflows.newPeriodCloseTemplateDesk(store, clock);
            try {
                flow.start("period-close-template-0");
            } catch (RuntimeException failure) {
                return false;
            }
            List<PeriodCloseTemplate> items = store.list();
            PeriodCloseTemplateReport report = PeriodCloseTemplateReports.buildPeriodCloseTemplateReport("Period Close Template", items, clock);
            System.out.println(report.render());
            return flow.reviewStale((int) (System.currentTimeMillis() / 1000L)) >= 0;
        });
        commands.put("regional-journal-ledger", () -> {
            RegionalJournalLedgerStore store = RegionalJournalLedgerStores.newMemoryRegionalJournalLedgerStore();
            for (int index = 0; index < 7; index++) {
                store.save(
                        RegionalJournalLedgers.newRegionalJournalLedger(
                                String.format("regional-journal-ledger-%s", index),
                                String.format("Sample regional journal ledger %s", index)));
            }
            RegionalJournalLedgerWorkflow flow = RegionalJournalLedgerWorkflows.newRegionalJournalLedgerWorkflow(store, clock);
            try {
                flow.submit("regional-journal-ledger-0");
            } catch (RuntimeException failure) {
                return false;
            }
            List<RegionalJournalLedger> items = store.list();
            RegionalJournalLedgerReport report = RegionalJournalLedgerReports.buildRegionalJournalLedgerReport(
                    "Regional Journal Ledger",
                    items,
                    clock);
            System.out.println(report.render());
            return flow.scan((int) (System.currentTimeMillis() / 1000L)) >= 0;
        });
        commands.put("reconciliation-milestone", () -> {
            ReconciliationMilestoneStore store = ReconciliationMilestoneStores.newMemoryReconciliationMilestoneStore();
            for (int index = 0; index < 3; index++) {
                store.save(
                        ReconciliationMilestones.newReconciliationMilestone(
                                String.format("reconciliation-milestone-%s", index),
                                String.format("Sample reconciliation milestone %s", index)));
            }
            ReconciliationMilestoneWorkflow flow = ReconciliationMilestoneWorkflows.newReconciliationMilestoneWorkflow(
                    store,
                    clock,
                    Flags.newRegistry());
            try {
                flow.advance("reconciliation-milestone-0");
            } catch (RuntimeException failure) {
                return false;
            }
            List<ReconciliationMilestone> items = store.list();
            ReconciliationMilestoneReport report = ReconciliationMilestoneReports.buildReconciliationMilestoneReport(
                    "Reconciliation Milestone",
                    items,
                    clock);
            System.out.println(report.render());
            return flow.scan((int) (System.currentTimeMillis() / 1000L)) >= 0;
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
