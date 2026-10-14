package com.acme.finance.ops.cashmgmtsync;

import com.acme.finance.platform.ChannelRegistry;
import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;

/** Command cashmgmt-sync runs cashmgmt's sync jobs: each reads one service's records and hands them on. */
public final class CashmgmtSync {
    private CashmgmtSync() {}

    public static void main(String[] args) {
        String target = System.getenv().getOrDefault("ACME_MESH", "localhost:15001");
        ManagedChannel mesh = ManagedChannelBuilder.forTarget(target).usePlaintext().build();
        ChannelRegistry channels = ChannelRegistry.fixed(mesh);
        int failed = 0;
        try {
            try {
                ReplayCustomerSegmentId.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("replay customer segment id failed: " + failure.getMessage());
            }
            try {
                SyncTaxWithholdingLifecycleMessage.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("sync tax withholding lifecycle message failed: " + failure.getMessage());
            }
            try {
                PropagateStatementWorkflowsToken.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("propagate statement workflows token failed: " + failure.getMessage());
            }
            try {
                SyncAuditTrailId.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("sync audit trail id failed: " + failure.getMessage());
            }
            try {
                PushPayStubsId.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("push pay stubs id failed: " + failure.getMessage());
            }
            try {
                RouteMarketingCampaignsMessage.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("route marketing campaigns message failed: " + failure.getMessage());
            }
            try {
                SyncFixedAssetMessage.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("sync fixed asset message failed: " + failure.getMessage());
            }
            try {
                HandOffEInvoiceApprovalStatusStatus.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("hand off e invoice approval status status failed: " + failure.getMessage());
            }
            try {
                ExportOrderNumber.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("export order number failed: " + failure.getMessage());
            }
            try {
                ReplayCarePlanMessage.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("replay care plan message failed: " + failure.getMessage());
            }
            try {
                CopyFiscalPeriodExportStatus.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("copy fiscal period export status failed: " + failure.getMessage());
            }
            try {
                ForwardGetFeatureFlagsMessage.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("forward get feature flags message failed: " + failure.getMessage());
            }
            try {
                HandOffPaymentTermsDescription.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("hand off payment terms description failed: " + failure.getMessage());
            }
            try {
                SettleBenefitPlanStatus.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("settle benefit plan status failed: " + failure.getMessage());
            }
            try {
                MirrorCustomerId.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("mirror customer id failed: " + failure.getMessage());
            }
            try {
                PropagateTelemetryReadingOptionsId.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("propagate telemetry reading options id failed: " + failure.getMessage());
            }
            try {
                RelayRateLimitId.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("relay rate limit id failed: " + failure.getMessage());
            }
            try {
                RelayPaymentPromiseStatus.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("relay payment promise status failed: " + failure.getMessage());
            }
            try {
                ForwardCashPositionId.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("forward cash position id failed: " + failure.getMessage());
            }
            try {
                MirrorControlsMessage.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("mirror controls message failed: " + failure.getMessage());
            }
            try {
                MirrorAuditEventId.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("mirror audit event id failed: " + failure.getMessage());
            }
            try {
                ExportCollectionMessage.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("export collection message failed: " + failure.getMessage());
            }
            try {
                PropagateDeductionId.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("propagate deduction id failed: " + failure.getMessage());
            }
            try {
                MirrorPremiumMessage.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("mirror premium message failed: " + failure.getMessage());
            }
            try {
                CopyBillingAccountMessage.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("copy billing account message failed: " + failure.getMessage());
            }
            try {
                ForwardPayRunDecisionId.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("forward pay run decision id failed: " + failure.getMessage());
            }
            try {
                CarryGiftCardsToken.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("carry gift cards token failed: " + failure.getMessage());
            }
        } finally {
            mesh.shutdown();
        }
        if (failed > 0) {
            System.exit(1);
        }
    }
}
