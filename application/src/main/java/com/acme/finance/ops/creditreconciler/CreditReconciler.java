package com.acme.finance.ops.creditreconciler;

import com.acme.finance.platform.ChannelRegistry;
import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;

/** Command credit-reconciler runs credit's reconciler jobs: each reads one service's records and hands them on. */
public final class CreditReconciler {
    private CreditReconciler() {}

    public static void main(String[] args) {
        String target = System.getenv().getOrDefault("ACME_MESH", "localhost:15001");
        ManagedChannel mesh = ManagedChannelBuilder.forTarget(target).usePlaintext().build();
        ChannelRegistry channels = ChannelRegistry.fixed(mesh);
        int failed = 0;
        try {
            try {
                ExportPreferenceId.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("export preference id failed: " + failure.getMessage());
            }
            try {
                SyncLoanMessage.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("sync loan message failed: " + failure.getMessage());
            }
            try {
                BackfillPurchaseRequisitionNotes.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("backfill purchase requisition notes failed: " + failure.getMessage());
            }
            try {
                PropagateDunningId.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("propagate dunning id failed: " + failure.getMessage());
            }
            try {
                ForwardPaymentTermsName.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("forward payment terms name failed: " + failure.getMessage());
            }
            try {
                PushRfqApprovalStatus.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("push rfq approval status failed: " + failure.getMessage());
            }
            try {
                BackfillDunningsMessage.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("backfill dunnings message failed: " + failure.getMessage());
            }
            try {
                RelayAuditTrailVersionId.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("relay audit trail version id failed: " + failure.getMessage());
            }
            try {
                ReplayAnomalyMessage.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("replay anomaly message failed: " + failure.getMessage());
            }
            try {
                PushPurchaseRequisitionOptionsId.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("push purchase requisition options id failed: " + failure.getMessage());
            }
            try {
                BackfillDepreciationWorkflowId.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("backfill depreciation workflow id failed: " + failure.getMessage());
            }
            try {
                MirrorFinanceWorkspacesId.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("mirror finance workspaces id failed: " + failure.getMessage());
            }
            try {
                MirrorFixedAssetsId.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("mirror fixed assets id failed: " + failure.getMessage());
            }
            try {
                HandOffDeductionReportStatus.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("hand off deduction report status failed: " + failure.getMessage());
            }
            try {
                CarryLabelingTasksStatus.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("carry labeling tasks status failed: " + failure.getMessage());
            }
            try {
                SyncPreferenceDecisionId.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("sync preference decision id failed: " + failure.getMessage());
            }
            try {
                RoutePreferenceReportsMessage.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("route preference reports message failed: " + failure.getMessage());
            }
            try {
                ReplayAllocationName.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("replay allocation name failed: " + failure.getMessage());
            }
            try {
                MirrorAttestationApprovalStatus.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("mirror attestation approval status failed: " + failure.getMessage());
            }
            try {
                SettleBoxOfficeSaleId.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("settle box office sale id failed: " + failure.getMessage());
            }
            try {
                SyncAttestationReportMessage.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("sync attestation report message failed: " + failure.getMessage());
            }
            try {
                BackfillTimesheetNotes.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("backfill timesheet notes failed: " + failure.getMessage());
            }
            try {
                ReplayRenewalWorkflowId.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("replay renewal workflow id failed: " + failure.getMessage());
            }
            try {
                RelayPurchaseRequisitionsToken.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("relay purchase requisitions token failed: " + failure.getMessage());
            }
            try {
                CarryHouseholdCalculationMessage.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("carry household calculation message failed: " + failure.getMessage());
            }
            try {
                MirrorGetRouteBindingsId.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("mirror get route bindings id failed: " + failure.getMessage());
            }
            try {
                ExportTaxWithholdingId.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("export tax withholding id failed: " + failure.getMessage());
            }
            try {
                SettleContractId.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("settle contract id failed: " + failure.getMessage());
            }
        } finally {
            mesh.shutdown();
        }
        if (failed > 0) {
            System.exit(1);
        }
    }
}
