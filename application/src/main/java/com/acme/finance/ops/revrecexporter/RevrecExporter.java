package com.acme.finance.ops.revrecexporter;

import com.acme.finance.platform.ChannelRegistry;
import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;

/** Command revrec-exporter runs revrec's exporter jobs: each reads one service's records and hands them on. */
public final class RevrecExporter {
    private RevrecExporter() {}

    public static void main(String[] args) {
        String target = System.getenv().getOrDefault("ACME_MESH", "localhost:15001");
        ManagedChannel mesh = ManagedChannelBuilder.forTarget(target).usePlaintext().build();
        ChannelRegistry channels = ChannelRegistry.fixed(mesh);
        int failed = 0;
        try {
            try {
                HandOffAdmissionKind.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("hand off admission kind failed: " + failure.getMessage());
            }
            try {
                SyncControlEligibilityStatus.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("sync control eligibility status failed: " + failure.getMessage());
            }
            try {
                CarryStandingOrderDecisionStatus.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("carry standing order decision status failed: " + failure.getMessage());
            }
            try {
                ExportAccessPolicyDescription.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("export access policy description failed: " + failure.getMessage());
            }
            try {
                ReplayBudgetLineReportId.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("replay budget line report id failed: " + failure.getMessage());
            }
            try {
                MirrorProductCode.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("mirror product code failed: " + failure.getMessage());
            }
            try {
                RouteManagedDeviceCode.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("route managed device code failed: " + failure.getMessage());
            }
            try {
                BackfillIncidentId.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("backfill incident id failed: " + failure.getMessage());
            }
            try {
                CarryCollectionsToken.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("carry collections token failed: " + failure.getMessage());
            }
            try {
                CopyFanSessionsStatus.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("copy fan sessions status failed: " + failure.getMessage());
            }
            try {
                SettlePageCompositionsStatus.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("settle page compositions status failed: " + failure.getMessage());
            }
            try {
                ForwardPurchaseRequisitionNumber.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("forward purchase requisition number failed: " + failure.getMessage());
            }
            try {
                RouteReceiptOptionsNotes.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("route receipt options notes failed: " + failure.getMessage());
            }
            try {
                RelayRoutesId.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("relay routes id failed: " + failure.getMessage());
            }
            try {
                CopyCollectionCaseSubject.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("copy collection case subject failed: " + failure.getMessage());
            }
            try {
                ForwardReconciliationId.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("forward reconciliation id failed: " + failure.getMessage());
            }
            try {
                ExportPurchaseOrderId.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("export purchase order id failed: " + failure.getMessage());
            }
            try {
                PropagateExpenseReportStatus.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("propagate expense report status failed: " + failure.getMessage());
            }
            try {
                ReplayRetentionPolicyUpdatesStatus.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("replay retention policy updates status failed: " + failure.getMessage());
            }
            try {
                CarryPurchaseRequisitionRulesNotes.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("carry purchase requisition rules notes failed: " + failure.getMessage());
            }
            try {
                SyncRepaymentReportMessage.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("sync repayment report message failed: " + failure.getMessage());
            }
            try {
                HandOffSupplierRiskId.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("hand off supplier risk id failed: " + failure.getMessage());
            }
        } finally {
            mesh.shutdown();
        }
        if (failed > 0) {
            System.exit(1);
        }
    }
}
