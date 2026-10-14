package com.acme.finance.ops.taxopsrelay;

import com.acme.finance.platform.ChannelRegistry;
import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;

/** Command taxops-relay runs taxops's relay jobs: each reads one service's records and hands them on. */
public final class TaxopsRelay {
    private TaxopsRelay() {}

    public static void main(String[] args) {
        String target = System.getenv().getOrDefault("ACME_MESH", "localhost:15001");
        ManagedChannel mesh = ManagedChannelBuilder.forTarget(target).usePlaintext().build();
        ChannelRegistry channels = ChannelRegistry.fixed(mesh);
        int failed = 0;
        try {
            try {
                ForwardCreditNoteId.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("forward credit note id failed: " + failure.getMessage());
            }
            try {
                ExportBudgetCode.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("export budget code failed: " + failure.getMessage());
            }
            try {
                SyncSanctionCalculationStatus.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("sync sanction calculation status failed: " + failure.getMessage());
            }
            try {
                ReplayFormCalculationNumber.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("replay form calculation number failed: " + failure.getMessage());
            }
            try {
                ForwardDeductionWorkflowId.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("forward deduction workflow id failed: " + failure.getMessage());
            }
            try {
                HandOffBuildingsStatus.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("hand off buildings status failed: " + failure.getMessage());
            }
            try {
                BackfillPayRunNotes.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("backfill pay run notes failed: " + failure.getMessage());
            }
            try {
                SettleChartOfAccountsWorkflowMessage.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("settle chart of accounts workflow message failed: " + failure.getMessage());
            }
            try {
                RouteRegisteredModelsMessage.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("route registered models message failed: " + failure.getMessage());
            }
            try {
                RouteHouseholdsId.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("route households id failed: " + failure.getMessage());
            }
            try {
                SyncHouseholdsName.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("sync households name failed: " + failure.getMessage());
            }
            try {
                PushPayRunsMessage.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("push pay runs message failed: " + failure.getMessage());
            }
            try {
                BackfillLedgerAccountId.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("backfill ledger account id failed: " + failure.getMessage());
            }
            try {
                RelayPayStubNumber.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("relay pay stub number failed: " + failure.getMessage());
            }
            try {
                PropagateStressTestId.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("propagate stress test id failed: " + failure.getMessage());
            }
            try {
                ForwardPayStubWorkflowId.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("forward pay stub workflow id failed: " + failure.getMessage());
            }
            try {
                MirrorSoftwareLicenseCalculationId.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("mirror software license calculation id failed: " + failure.getMessage());
            }
            try {
                MirrorReviewNumber.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("mirror review number failed: " + failure.getMessage());
            }
            try {
                RouteAllocationApprovalStatusId.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("route allocation approval status id failed: " + failure.getMessage());
            }
            try {
                RelayPaymentTermId.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("relay payment term id failed: " + failure.getMessage());
            }
            try {
                SettleInvoiceTemplatesToken.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("settle invoice templates token failed: " + failure.getMessage());
            }
            try {
                SettlePayStubId.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("settle pay stub id failed: " + failure.getMessage());
            }
            try {
                PropagateStandingOrdersStatus.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("propagate standing orders status failed: " + failure.getMessage());
            }
            try {
                CarryTripNumber.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("carry trip number failed: " + failure.getMessage());
            }
            try {
                SyncReceiptMessage.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("sync receipt message failed: " + failure.getMessage());
            }
            try {
                ExportAuditTrailExportId.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("export audit trail export id failed: " + failure.getMessage());
            }
            try {
                SyncTimesheetId.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("sync timesheet id failed: " + failure.getMessage());
            }
            try {
                PushAssetTransferStatus.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("push asset transfer status failed: " + failure.getMessage());
            }
        } finally {
            mesh.shutdown();
        }
        if (failed > 0) {
            System.exit(1);
        }
    }
}
