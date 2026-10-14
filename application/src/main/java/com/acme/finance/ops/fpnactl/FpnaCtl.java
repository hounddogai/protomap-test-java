package com.acme.finance.ops.fpnactl;

import com.acme.finance.fpna.planversion.reservation.PlanVersionSegment;
import com.acme.finance.fpna.planversion.reservation.PlanVersionSegmentReport;
import com.acme.finance.fpna.planversion.reservation.PlanVersionSegmentReports;
import com.acme.finance.fpna.planversion.reservation.PlanVersionSegmentStore;
import com.acme.finance.fpna.planversion.reservation.PlanVersionSegmentStores;
import com.acme.finance.fpna.planversion.reservation.PlanVersionSegmentWorkflow;
import com.acme.finance.fpna.planversion.reservation.PlanVersionSegmentWorkflows;
import com.acme.finance.fpna.planversion.reservation.PlanVersionSegments;
import com.acme.finance.fpna.scenario.template.ScenarioRequest;
import com.acme.finance.fpna.scenario.template.ScenarioRequestDesk;
import com.acme.finance.fpna.scenario.template.ScenarioRequestReport;
import com.acme.finance.fpna.scenario.template.ScenarioRequestReports;
import com.acme.finance.fpna.scenario.template.ScenarioRequestStore;
import com.acme.finance.fpna.scenario.template.ScenarioRequestStores;
import com.acme.finance.fpna.scenario.template.ScenarioRequestWorkflows;
import com.acme.finance.fpna.scenario.template.ScenarioRequests;
import com.acme.finance.fpna.variance.threshold.PrimaryVarianceThreshold;
import com.acme.finance.fpna.variance.threshold.PrimaryVarianceThresholdCoordinator;
import com.acme.finance.fpna.variance.threshold.PrimaryVarianceThresholdReport;
import com.acme.finance.fpna.variance.threshold.PrimaryVarianceThresholdReports;
import com.acme.finance.fpna.variance.threshold.PrimaryVarianceThresholdStore;
import com.acme.finance.fpna.variance.threshold.PrimaryVarianceThresholdStores;
import com.acme.finance.fpna.variance.threshold.PrimaryVarianceThresholdWorkflows;
import com.acme.finance.fpna.variance.threshold.PrimaryVarianceThresholds;
import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.clock.Clocks;
import com.acme.finance.kit.flags.Flags;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.function.BooleanSupplier;

/** Command fpnactl runs fpna's jobs against sample data. */
public final class FpnaCtl {
    private FpnaCtl() {}

    public static void main(String[] args) {
        Clock clock = Clocks.system();
        Map<String, BooleanSupplier> commands = new LinkedHashMap<>();
        commands.put("plan-version-segment", () -> {
            PlanVersionSegmentStore store = PlanVersionSegmentStores.newMemoryPlanVersionSegmentStore();
            for (int index = 0; index < 3; index++) {
                store.save(
                        PlanVersionSegments.newPlanVersionSegment(
                                String.format("plan-version-segment-%s", index),
                                String.format("Sample plan version segment %s", index)));
            }
            PlanVersionSegmentWorkflow flow = PlanVersionSegmentWorkflows.newPlanVersionSegmentWorkflow(store, clock);
            try {
                flow.submit("plan-version-segment-0");
            } catch (RuntimeException failure) {
                return false;
            }
            List<PlanVersionSegment> items = store.list();
            PlanVersionSegmentReport report = PlanVersionSegmentReports.buildPlanVersionSegmentReport("Plan Version Segment", items, clock);
            System.out.println(report.render());
            return flow.audit((int) (System.currentTimeMillis() / 1000L)) >= 0;
        });
        commands.put("scenario-request", () -> {
            ScenarioRequestStore store = ScenarioRequestStores.newMemoryScenarioRequestStore();
            for (int index = 0; index < 8; index++) {
                store.save(
                        ScenarioRequests.newScenarioRequest(
                                String.format("scenario-request-%s", index),
                                String.format("Sample scenario request %s", index)));
            }
            ScenarioRequestDesk flow = ScenarioRequestWorkflows.newScenarioRequestDesk(store, clock, Flags.newRegistry());
            try {
                flow.start("scenario-request-0");
            } catch (RuntimeException failure) {
                return false;
            }
            List<ScenarioRequest> items = store.list();
            ScenarioRequestReport report = ScenarioRequestReports.buildScenarioRequestReport("Scenario Request", items, clock);
            System.out.println(report.render());
            return flow.sweep((int) (System.currentTimeMillis() / 1000L)) >= 0;
        });
        commands.put("primary-variance-threshold", () -> {
            PrimaryVarianceThresholdStore store = PrimaryVarianceThresholdStores.newMemoryPrimaryVarianceThresholdStore();
            for (int index = 0; index < 6; index++) {
                store.save(
                        PrimaryVarianceThresholds.newPrimaryVarianceThreshold(
                                String.format("primary-variance-threshold-%s", index),
                                String.format("Sample primary variance threshold %s", index)));
            }
            PrimaryVarianceThresholdCoordinator flow = PrimaryVarianceThresholdWorkflows.newPrimaryVarianceThresholdCoordinator(store, clock);
            try {
                flow.start("primary-variance-threshold-0");
            } catch (RuntimeException failure) {
                return false;
            }
            List<PrimaryVarianceThreshold> items = store.list();
            PrimaryVarianceThresholdReport report = PrimaryVarianceThresholdReports.buildPrimaryVarianceThresholdReport(
                    "Primary Variance Threshold",
                    items,
                    clock);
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
