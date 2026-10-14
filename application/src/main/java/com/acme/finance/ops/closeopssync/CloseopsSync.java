package com.acme.finance.ops.closeopssync;

import com.acme.finance.platform.ChannelRegistry;
import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;

/** Command closeops-sync runs closeops's sync jobs: each reads one service's records and hands them on. */
public final class CloseopsSync {
    private CloseopsSync() {}

    public static void main(String[] args) {
        String target = System.getenv().getOrDefault("ACME_MESH", "localhost:15001");
        ManagedChannel mesh = ManagedChannelBuilder.forTarget(target).usePlaintext().build();
        ChannelRegistry channels = ChannelRegistry.fixed(mesh);
        int failed = 0;
        try {
            try {
                BackfillRateLimitsMessage.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("backfill rate limits message failed: " + failure.getMessage());
            }
            try {
                ReplayFeatureViewsUri.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("replay feature views uri failed: " + failure.getMessage());
            }
            try {
                SettleShiftsId.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("settle shifts id failed: " + failure.getMessage());
            }
            try {
                HandOffConversationSubject.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("hand off conversation subject failed: " + failure.getMessage());
            }
            try {
                PropagateAuditEventsToken.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("propagate audit events token failed: " + failure.getMessage());
            }
            try {
                HandOffVarianceStatus.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("hand off variance status failed: " + failure.getMessage());
            }
            try {
                PropagateBudgetLinesId.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("propagate budget lines id failed: " + failure.getMessage());
            }
            try {
                HandOffCreditNoteStatus.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("hand off credit note status failed: " + failure.getMessage());
            }
            try {
                MirrorUnderwritingReportMessage.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("mirror underwriting report message failed: " + failure.getMessage());
            }
            try {
                ExportReceiptsId.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("export receipts id failed: " + failure.getMessage());
            }
            try {
                SyncCreditNoteId.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("sync credit note id failed: " + failure.getMessage());
            }
            try {
                ForwardDepreciationId.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("forward depreciation id failed: " + failure.getMessage());
            }
            try {
                BackfillCorporateEventsId.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("backfill corporate events id failed: " + failure.getMessage());
            }
            try {
                RouteDunningTotalsMessage.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("route dunning totals message failed: " + failure.getMessage());
            }
            try {
                CopyPendingAllocationsId.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("copy pending allocations id failed: " + failure.getMessage());
            }
            try {
                ExportVehiclesStatus.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("export vehicles status failed: " + failure.getMessage());
            }
            try {
                SettleCustomerId.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("settle customer id failed: " + failure.getMessage());
            }
            try {
                ReplaySupplierWorkflowId.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("replay supplier workflow id failed: " + failure.getMessage());
            }
            try {
                ForwardReconciliationSubject.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("forward reconciliation subject failed: " + failure.getMessage());
            }
            try {
                SettleFuelCardCode.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("settle fuel card code failed: " + failure.getMessage());
            }
            try {
                RouteComplianceCaseId.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("route compliance case id failed: " + failure.getMessage());
            }
        } finally {
            mesh.shutdown();
        }
        if (failed > 0) {
            System.exit(1);
        }
    }
}
