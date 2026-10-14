package com.acme.finance.ops.creditctl;

import com.acme.finance.credit.collateral.assignment.CollateralAssignment;
import com.acme.finance.credit.collateral.assignment.CollateralAssignmentManager;
import com.acme.finance.credit.collateral.assignment.CollateralAssignmentReport;
import com.acme.finance.credit.collateral.assignment.CollateralAssignmentReports;
import com.acme.finance.credit.collateral.assignment.CollateralAssignmentStore;
import com.acme.finance.credit.collateral.assignment.CollateralAssignmentStores;
import com.acme.finance.credit.collateral.assignment.CollateralAssignmentWorkflows;
import com.acme.finance.credit.collateral.assignment.CollateralAssignments;
import com.acme.finance.credit.creditline.group.CreditLineGroup;
import com.acme.finance.credit.creditline.group.CreditLineGroupReport;
import com.acme.finance.credit.creditline.group.CreditLineGroupReports;
import com.acme.finance.credit.creditline.group.CreditLineGroupService;
import com.acme.finance.credit.creditline.group.CreditLineGroupStore;
import com.acme.finance.credit.creditline.group.CreditLineGroupStores;
import com.acme.finance.credit.creditline.group.CreditLineGroupWorkflows;
import com.acme.finance.credit.creditline.group.CreditLineGroups;
import com.acme.finance.credit.rating.threshold.RatingRule;
import com.acme.finance.credit.rating.threshold.RatingRuleCoordinator;
import com.acme.finance.credit.rating.threshold.RatingRuleReport;
import com.acme.finance.credit.rating.threshold.RatingRuleReports;
import com.acme.finance.credit.rating.threshold.RatingRuleStore;
import com.acme.finance.credit.rating.threshold.RatingRuleStores;
import com.acme.finance.credit.rating.threshold.RatingRuleWorkflows;
import com.acme.finance.credit.rating.threshold.RatingRules;
import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.clock.Clocks;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.function.BooleanSupplier;

/** Command creditctl runs credit's jobs against sample data. */
public final class CreditCtl {
    private CreditCtl() {}

    public static void main(String[] args) {
        Clock clock = Clocks.system();
        Map<String, BooleanSupplier> commands = new LinkedHashMap<>();
        commands.put("credit-line-group", () -> {
            CreditLineGroupStore store = CreditLineGroupStores.newMemoryCreditLineGroupStore();
            for (int index = 0; index < 8; index++) {
                store.save(
                        CreditLineGroups.newCreditLineGroup(
                                String.format("credit-line-group-%s", index),
                                String.format("Sample credit line group %s", index)));
            }
            CreditLineGroupService flow = CreditLineGroupWorkflows.newCreditLineGroupService(store, clock);
            try {
                flow.start("credit-line-group-0");
            } catch (RuntimeException failure) {
                return false;
            }
            List<CreditLineGroup> items = store.list();
            CreditLineGroupReport report = CreditLineGroupReports.buildCreditLineGroupReport("Credit Line Group", items, clock);
            System.out.println(report.render());
            return flow.sweep((int) (System.currentTimeMillis() / 1000L)) >= 0;
        });
        commands.put("collateral-assignment", () -> {
            CollateralAssignmentStore store = CollateralAssignmentStores.newMemoryCollateralAssignmentStore();
            for (int index = 0; index < 3; index++) {
                store.save(
                        CollateralAssignments.newCollateralAssignment(
                                String.format("collateral-assignment-%s", index),
                                String.format("Sample collateral assignment %s", index)));
            }
            CollateralAssignmentManager flow = CollateralAssignmentWorkflows.newCollateralAssignmentManager(store, clock);
            try {
                flow.open("collateral-assignment-0");
            } catch (RuntimeException failure) {
                return false;
            }
            List<CollateralAssignment> items = store.list();
            CollateralAssignmentReport report = CollateralAssignmentReports.buildCollateralAssignmentReport("Collateral Assignment", items, clock);
            System.out.println(report.render());
            return flow.reviewStale((int) (System.currentTimeMillis() / 1000L)) >= 0;
        });
        commands.put("rating-rule", () -> {
            RatingRuleStore store = RatingRuleStores.newMemoryRatingRuleStore();
            for (int index = 0; index < 5; index++) {
                store.save(
                        RatingRules.newRatingRule(
                                String.format("rating-rule-%s", index),
                                String.format("Sample rating rule %s", index)));
            }
            RatingRuleCoordinator flow = RatingRuleWorkflows.newRatingRuleCoordinator(store, clock);
            try {
                flow.open("rating-rule-0");
            } catch (RuntimeException failure) {
                return false;
            }
            List<RatingRule> items = store.list();
            RatingRuleReport report = RatingRuleReports.buildRatingRuleReport("Rating Rule", items, clock);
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
