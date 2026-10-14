package com.acme.finance.ops.taxopssweeper;

import com.acme.finance.platform.ChannelRegistry;
import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;

/** Command taxops-sweeper runs taxops's sweeper jobs: each reads one service's records and hands them on. */
public final class TaxopsSweeper {
    private TaxopsSweeper() {}

    public static void main(String[] args) {
        String target = System.getenv().getOrDefault("ACME_MESH", "localhost:15001");
        ManagedChannel mesh = ManagedChannelBuilder.forTarget(target).usePlaintext().build();
        ChannelRegistry channels = ChannelRegistry.fixed(mesh);
        int failed = 0;
        try {
            try {
                MirrorCashPositionWorkflowsId.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("mirror cash position workflows id failed: " + failure.getMessage());
            }
            try {
                MirrorLedgerAccountsStatus.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("mirror ledger accounts status failed: " + failure.getMessage());
            }
            try {
                SettleStressTestId.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("settle stress test id failed: " + failure.getMessage());
            }
            try {
                HandOffLabelingTaskMessage.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("hand off labeling task message failed: " + failure.getMessage());
            }
            try {
                RelayStatementMessage.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("relay statement message failed: " + failure.getMessage());
            }
            try {
                BackfillPolicyId.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("backfill policy id failed: " + failure.getMessage());
            }
            try {
                MirrorBillingAccountMessage.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("mirror billing account message failed: " + failure.getMessage());
            }
            try {
                ForwardLoyaltyMemberId.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("forward loyalty member id failed: " + failure.getMessage());
            }
            try {
                SyncRenewalStatus.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("sync renewal status failed: " + failure.getMessage());
            }
            try {
                SyncExpensePolicyStatus.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("sync expense policy status failed: " + failure.getMessage());
            }
            try {
                HandOffLineageNodeStatus.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("hand off lineage node status failed: " + failure.getMessage());
            }
            try {
                CarryVarianceOptionsSubject.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("carry variance options subject failed: " + failure.getMessage());
            }
            try {
                HandOffPageCompositionsToken.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("hand off page compositions token failed: " + failure.getMessage());
            }
            try {
                BackfillLoanId.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("backfill loan id failed: " + failure.getMessage());
            }
            try {
                ReplayGetRoutesMessage.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("replay get routes message failed: " + failure.getMessage());
            }
            try {
                RouteApprovalInboxId.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("route approval inbox id failed: " + failure.getMessage());
            }
            try {
                ExportCloseChecklistTestNoticeStatus.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("export close checklist test notice status failed: " + failure.getMessage());
            }
            try {
                SettlePurchaseRequisitionMessage.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("settle purchase requisition message failed: " + failure.getMessage());
            }
            try {
                RouteReceiptStatus.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("route receipt status failed: " + failure.getMessage());
            }
            try {
                ExportPolicyLifecycleMessage.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("export policy lifecycle message failed: " + failure.getMessage());
            }
            try {
                HandOffEInvoiceCode.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("hand off e invoice code failed: " + failure.getMessage());
            }
            try {
                ForwardFixedAssetsStatus.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("forward fixed assets status failed: " + failure.getMessage());
            }
        } finally {
            mesh.shutdown();
        }
        if (failed > 0) {
            System.exit(1);
        }
    }
}
