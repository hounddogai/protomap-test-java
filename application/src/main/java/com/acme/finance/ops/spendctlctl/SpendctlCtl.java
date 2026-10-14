package com.acme.finance.ops.spendctlctl;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.clock.Clocks;
import com.acme.finance.kit.flags.Flags;
import com.acme.finance.spendctl.approvalchain.assignment.ApprovalChainAssignment;
import com.acme.finance.spendctl.approvalchain.assignment.ApprovalChainAssignmentManager;
import com.acme.finance.spendctl.approvalchain.assignment.ApprovalChainAssignmentReport;
import com.acme.finance.spendctl.approvalchain.assignment.ApprovalChainAssignmentReports;
import com.acme.finance.spendctl.approvalchain.assignment.ApprovalChainAssignmentStore;
import com.acme.finance.spendctl.approvalchain.assignment.ApprovalChainAssignmentStores;
import com.acme.finance.spendctl.approvalchain.assignment.ApprovalChainAssignmentWorkflows;
import com.acme.finance.spendctl.approvalchain.assignment.ApprovalChainAssignments;
import com.acme.finance.spendctl.policybreach.ledger.PolicyBreachAdjustment;
import com.acme.finance.spendctl.policybreach.ledger.PolicyBreachAdjustmentDesk;
import com.acme.finance.spendctl.policybreach.ledger.PolicyBreachAdjustmentReport;
import com.acme.finance.spendctl.policybreach.ledger.PolicyBreachAdjustmentReports;
import com.acme.finance.spendctl.policybreach.ledger.PolicyBreachAdjustmentStore;
import com.acme.finance.spendctl.policybreach.ledger.PolicyBreachAdjustmentStores;
import com.acme.finance.spendctl.policybreach.ledger.PolicyBreachAdjustmentWorkflows;
import com.acme.finance.spendctl.policybreach.ledger.PolicyBreachAdjustments;
import com.acme.finance.spendctl.purchasecard.plan.PurchaseCardPlan;
import com.acme.finance.spendctl.purchasecard.plan.PurchaseCardPlanReport;
import com.acme.finance.spendctl.purchasecard.plan.PurchaseCardPlanReports;
import com.acme.finance.spendctl.purchasecard.plan.PurchaseCardPlanStore;
import com.acme.finance.spendctl.purchasecard.plan.PurchaseCardPlanStores;
import com.acme.finance.spendctl.purchasecard.plan.PurchaseCardPlanWorkflow;
import com.acme.finance.spendctl.purchasecard.plan.PurchaseCardPlanWorkflows;
import com.acme.finance.spendctl.purchasecard.plan.PurchaseCardPlans;
import com.acme.finance.spendctl.spendlimit.window.SpendLimitProposal;
import com.acme.finance.spendctl.spendlimit.window.SpendLimitProposalCoordinator;
import com.acme.finance.spendctl.spendlimit.window.SpendLimitProposalReport;
import com.acme.finance.spendctl.spendlimit.window.SpendLimitProposalReports;
import com.acme.finance.spendctl.spendlimit.window.SpendLimitProposalStore;
import com.acme.finance.spendctl.spendlimit.window.SpendLimitProposalStores;
import com.acme.finance.spendctl.spendlimit.window.SpendLimitProposalWorkflows;
import com.acme.finance.spendctl.spendlimit.window.SpendLimitProposals;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.function.BooleanSupplier;

/** Command spendctlctl runs spendctl's jobs against sample data. */
public final class SpendctlCtl {
    private SpendctlCtl() {}

    public static void main(String[] args) {
        Clock clock = Clocks.system();
        Map<String, BooleanSupplier> commands = new LinkedHashMap<>();
        commands.put("purchase-card-plan", () -> {
            PurchaseCardPlanStore store = PurchaseCardPlanStores.newMemoryPurchaseCardPlanStore();
            for (int index = 0; index < 11; index++) {
                store.save(
                        PurchaseCardPlans.newPurchaseCardPlan(
                                String.format("purchase-card-plan-%s", index),
                                String.format("Sample purchase card plan %s", index)));
            }
            PurchaseCardPlanWorkflow flow = PurchaseCardPlanWorkflows.newPurchaseCardPlanWorkflow(store, clock);
            try {
                flow.open("purchase-card-plan-0");
            } catch (RuntimeException failure) {
                return false;
            }
            List<PurchaseCardPlan> items = store.list();
            PurchaseCardPlanReport report = PurchaseCardPlanReports.buildPurchaseCardPlanReport("Purchase Card Plan", items, clock);
            System.out.println(report.render());
            return flow.audit((int) (System.currentTimeMillis() / 1000L)) >= 0;
        });
        commands.put("spend-limit-proposal", () -> {
            SpendLimitProposalStore store = SpendLimitProposalStores.newMemorySpendLimitProposalStore();
            for (int index = 0; index < 11; index++) {
                store.save(
                        SpendLimitProposals.newSpendLimitProposal(
                                String.format("spend-limit-proposal-%s", index),
                                String.format("Sample spend limit proposal %s", index)));
            }
            SpendLimitProposalCoordinator flow = SpendLimitProposalWorkflows.newSpendLimitProposalCoordinator(store, clock);
            try {
                flow.open("spend-limit-proposal-0");
            } catch (RuntimeException failure) {
                return false;
            }
            List<SpendLimitProposal> items = store.list();
            SpendLimitProposalReport report = SpendLimitProposalReports.buildSpendLimitProposalReport("Spend Limit Proposal", items, clock);
            System.out.println(report.render());
            return flow.reviewStale((int) (System.currentTimeMillis() / 1000L)) >= 0;
        });
        commands.put("approval-chain-assignment", () -> {
            ApprovalChainAssignmentStore store = ApprovalChainAssignmentStores.newMemoryApprovalChainAssignmentStore();
            for (int index = 0; index < 11; index++) {
                store.save(
                        ApprovalChainAssignments.newApprovalChainAssignment(
                                String.format("approval-chain-assignment-%s", index),
                                String.format("Sample approval chain assignment %s", index)));
            }
            ApprovalChainAssignmentManager flow = ApprovalChainAssignmentWorkflows.newApprovalChainAssignmentManager(store, clock);
            try {
                flow.submit("approval-chain-assignment-0");
            } catch (RuntimeException failure) {
                return false;
            }
            List<ApprovalChainAssignment> items = store.list();
            ApprovalChainAssignmentReport report = ApprovalChainAssignmentReports.buildApprovalChainAssignmentReport(
                    "Approval Chain Assignment",
                    items,
                    clock);
            System.out.println(report.render());
            return flow.sweep((int) (System.currentTimeMillis() / 1000L)) >= 0;
        });
        commands.put("policy-breach-adjustment", () -> {
            PolicyBreachAdjustmentStore store = PolicyBreachAdjustmentStores.newMemoryPolicyBreachAdjustmentStore();
            for (int index = 0; index < 8; index++) {
                store.save(
                        PolicyBreachAdjustments.newPolicyBreachAdjustment(
                                String.format("policy-breach-adjustment-%s", index),
                                String.format("Sample policy breach adjustment %s", index)));
            }
            PolicyBreachAdjustmentDesk flow = PolicyBreachAdjustmentWorkflows.newPolicyBreachAdjustmentDesk(store, clock, Flags.newRegistry());
            try {
                flow.advance("policy-breach-adjustment-0");
            } catch (RuntimeException failure) {
                return false;
            }
            List<PolicyBreachAdjustment> items = store.list();
            PolicyBreachAdjustmentReport report = PolicyBreachAdjustmentReports.buildPolicyBreachAdjustmentReport(
                    "Policy Breach Adjustment",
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
