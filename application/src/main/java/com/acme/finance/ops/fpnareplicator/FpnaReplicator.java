package com.acme.finance.ops.fpnareplicator;

import com.acme.finance.platform.ChannelRegistry;
import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;

/** Command fpna-replicator runs fpna's replicator jobs: each reads one service's records and hands them on. */
public final class FpnaReplicator {
    private FpnaReplicator() {}

    public static void main(String[] args) {
        String target = System.getenv().getOrDefault("ACME_MESH", "localhost:15001");
        ManagedChannel mesh = ManagedChannelBuilder.forTarget(target).usePlaintext().build();
        ChannelRegistry channels = ChannelRegistry.fixed(mesh);
        int failed = 0;
        try {
            try {
                RelayPaymentPromiseWorkflowMessage.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("relay payment promise workflow message failed: " + failure.getMessage());
            }
            try {
                PropagateReconciliationId.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("propagate reconciliation id failed: " + failure.getMessage());
            }
            try {
                ExportFiscalPeriodExportUri.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("export fiscal period export uri failed: " + failure.getMessage());
            }
            try {
                PushSupplierRatingCode.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("push supplier rating code failed: " + failure.getMessage());
            }
            try {
                PushLoanApplicationsId.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("push loan applications id failed: " + failure.getMessage());
            }
            try {
                SyncEInvoiceMessage.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("sync e invoice message failed: " + failure.getMessage());
            }
            try {
                RouteSanctionReportTimezone.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("route sanction report timezone failed: " + failure.getMessage());
            }
            try {
                BackfillFuelCardMessage.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("backfill fuel card message failed: " + failure.getMessage());
            }
            try {
                ReplayEInvoiceTotalsMessage.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("replay e invoice totals message failed: " + failure.getMessage());
            }
            try {
                ExportTaxWithholdingReportTimezone.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("export tax withholding report timezone failed: " + failure.getMessage());
            }
            try {
                SyncDatasetsToken.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("sync datasets token failed: " + failure.getMessage());
            }
            try {
                RelayAudienceDescription.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("relay audience description failed: " + failure.getMessage());
            }
            try {
                HandOffConsentRecordWorkflowId.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("hand off consent record workflow id failed: " + failure.getMessage());
            }
            try {
                ReplayRouteBindingsStatus.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("replay route bindings status failed: " + failure.getMessage());
            }
            try {
                ReplayCourseStatus.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("replay course status failed: " + failure.getMessage());
            }
            try {
                MirrorHouseholdReportId.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("mirror household report id failed: " + failure.getMessage());
            }
            try {
                RelayCorporateEventMessage.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("relay corporate event message failed: " + failure.getMessage());
            }
            try {
                MirrorLedgerAccountVersionId.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("mirror ledger account version id failed: " + failure.getMessage());
            }
            try {
                MirrorRetentionPolicyUpdatesName.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("mirror retention policy updates name failed: " + failure.getMessage());
            }
            try {
                ExportComplianceCaseMessage.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("export compliance case message failed: " + failure.getMessage());
            }
            try {
                SyncCustomerMessage.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("sync customer message failed: " + failure.getMessage());
            }
            try {
                SettleLineageNodeStatus.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("settle lineage node status failed: " + failure.getMessage());
            }
            try {
                ForwardFxHedgeMessage.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("forward fx hedge message failed: " + failure.getMessage());
            }
            try {
                SettleTelemetryReadingSource.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("settle telemetry reading source failed: " + failure.getMessage());
            }
            try {
                PropagateSupplierStatus.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("propagate supplier status failed: " + failure.getMessage());
            }
            try {
                CarryUnderwritingStatus.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("carry underwriting status failed: " + failure.getMessage());
            }
        } finally {
            mesh.shutdown();
        }
        if (failed > 0) {
            System.exit(1);
        }
    }
}
