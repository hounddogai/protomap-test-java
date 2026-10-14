package com.acme.finance.ops.fpnasweeper;

import com.acme.finance.platform.ChannelRegistry;
import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;

/** Command fpna-sweeper runs fpna's sweeper jobs: each reads one service's records and hands them on. */
public final class FpnaSweeper {
    private FpnaSweeper() {}

    public static void main(String[] args) {
        String target = System.getenv().getOrDefault("ACME_MESH", "localhost:15001");
        ManagedChannel mesh = ManagedChannelBuilder.forTarget(target).usePlaintext().build();
        ChannelRegistry channels = ChannelRegistry.fixed(mesh);
        int failed = 0;
        try {
            try {
                MirrorLedgerAccountEligibilityId.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("mirror ledger account eligibility id failed: " + failure.getMessage());
            }
            try {
                SyncBankTransferNotes.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("sync bank transfer notes failed: " + failure.getMessage());
            }
            try {
                HandOffAnalyticsEventsId.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("hand off analytics events id failed: " + failure.getMessage());
            }
            try {
                CopyPostingBatchStatus.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("copy posting batch status failed: " + failure.getMessage());
            }
            try {
                BackfillRouteBindingsMessage.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("backfill route bindings message failed: " + failure.getMessage());
            }
            try {
                RelayJobOpeningsNotes.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("relay job openings notes failed: " + failure.getMessage());
            }
            try {
                PushCashPositionMessage.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("push cash position message failed: " + failure.getMessage());
            }
            try {
                RelayPolicyMessage.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("relay policy message failed: " + failure.getMessage());
            }
            try {
                SyncBillingAccountsId.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("sync billing accounts id failed: " + failure.getMessage());
            }
            try {
                HandOffIncidentStatus.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("hand off incident status failed: " + failure.getMessage());
            }
            try {
                ForwardHouseholdWorkflowId.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("forward household workflow id failed: " + failure.getMessage());
            }
            try {
                ReplayAuditEventExportId.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("replay audit event export id failed: " + failure.getMessage());
            }
            try {
                SyncExpensePolicyStatus.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("sync expense policy status failed: " + failure.getMessage());
            }
            try {
                RouteVarianceImportStatus.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("route variance import status failed: " + failure.getMessage());
            }
            try {
                RouteRiskAssessmentSubject.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("route risk assessment subject failed: " + failure.getMessage());
            }
            try {
                MirrorExposureId.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("mirror exposure id failed: " + failure.getMessage());
            }
            try {
                SyncRepaymentCode.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("sync repayment code failed: " + failure.getMessage());
            }
            try {
                HandOffBillingAccountWorkflowStatus.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("hand off billing account workflow status failed: " + failure.getMessage());
            }
        } finally {
            mesh.shutdown();
        }
        if (failed > 0) {
            System.exit(1);
        }
    }
}
