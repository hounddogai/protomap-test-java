package com.acme.finance.ops.regreportmirror;

import com.acme.finance.platform.ChannelRegistry;
import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;

/** Command regreport-mirror runs regreport's mirror jobs: each reads one service's records and hands them on. */
public final class RegreportMirror {
    private RegreportMirror() {}

    public static void main(String[] args) {
        String target = System.getenv().getOrDefault("ACME_MESH", "localhost:15001");
        ManagedChannel mesh = ManagedChannelBuilder.forTarget(target).usePlaintext().build();
        ChannelRegistry channels = ChannelRegistry.fixed(mesh);
        int failed = 0;
        try {
            try {
                ExportControlCalculationId.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("export control calculation id failed: " + failure.getMessage());
            }
            try {
                CopyFinanceWorkspaceUpdatesId.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("copy finance workspace updates id failed: " + failure.getMessage());
            }
            try {
                BackfillMandateCode.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("backfill mandate code failed: " + failure.getMessage());
            }
            try {
                SyncDisposalId.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("sync disposal id failed: " + failure.getMessage());
            }
            try {
                RouteReviewId.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("route review id failed: " + failure.getMessage());
            }
            try {
                ForwardDatasetId.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("forward dataset id failed: " + failure.getMessage());
            }
            try {
                RelayExposureId.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("relay exposure id failed: " + failure.getMessage());
            }
            try {
                SettleReconciliationStatus.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("settle reconciliation status failed: " + failure.getMessage());
            }
            try {
                MirrorFinanceWorkspaceSourcesMessage.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("mirror finance workspace sources message failed: " + failure.getMessage());
            }
            try {
                ReplayPayRunRatesNotes.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("replay pay run rates notes failed: " + failure.getMessage());
            }
            try {
                ExportContractsId.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("export contracts id failed: " + failure.getMessage());
            }
            try {
                BackfillTaxWithholdingName.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("backfill tax withholding name failed: " + failure.getMessage());
            }
            try {
                SettleSuppliersStatus.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("settle suppliers status failed: " + failure.getMessage());
            }
            try {
                HandOffSupplierContractApprovalMessage.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("hand off supplier contract approval message failed: " + failure.getMessage());
            }
            try {
                HandOffPaymentTermApprovalStatusStatus.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("hand off payment term approval status status failed: " + failure.getMessage());
            }
            try {
                BackfillSupplierRiskId.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("backfill supplier risk id failed: " + failure.getMessage());
            }
            try {
                BackfillSponsorId.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("backfill sponsor id failed: " + failure.getMessage());
            }
            try {
                ReplayInvoiceTemplateStatus.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("replay invoice template status failed: " + failure.getMessage());
            }
        } finally {
            mesh.shutdown();
        }
        if (failed > 0) {
            System.exit(1);
        }
    }
}
