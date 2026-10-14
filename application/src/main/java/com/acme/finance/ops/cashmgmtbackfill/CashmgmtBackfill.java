package com.acme.finance.ops.cashmgmtbackfill;

import com.acme.finance.platform.ChannelRegistry;
import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;

/** Command cashmgmt-backfill runs cashmgmt's backfill jobs: each reads one service's records and hands them on. */
public final class CashmgmtBackfill {
    private CashmgmtBackfill() {}

    public static void main(String[] args) {
        String target = System.getenv().getOrDefault("ACME_MESH", "localhost:15001");
        ManagedChannel mesh = ManagedChannelBuilder.forTarget(target).usePlaintext().build();
        ChannelRegistry channels = ChannelRegistry.fixed(mesh);
        int failed = 0;
        try {
            try {
                ForwardAttestationReportId.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("forward attestation report id failed: " + failure.getMessage());
            }
            try {
                ReplayFiscalPeriodVersionsStatus.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("replay fiscal period versions status failed: " + failure.getMessage());
            }
            try {
                MirrorFxHedgesCode.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("mirror fx hedges code failed: " + failure.getMessage());
            }
            try {
                CarryTripId.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("carry trip id failed: " + failure.getMessage());
            }
            try {
                ExportGetBroadcastsMessage.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("export get broadcasts message failed: " + failure.getMessage());
            }
            try {
                PropagateAuditTrailStatus.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("propagate audit trail status failed: " + failure.getMessage());
            }
            try {
                ExportRepaymentEligibilityMessage.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("export repayment eligibility message failed: " + failure.getMessage());
            }
            try {
                PushGetMediaAssetsId.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("push get media assets id failed: " + failure.getMessage());
            }
            try {
                ExportAuditEventTestNoticeStatus.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("export audit event test notice status failed: " + failure.getMessage());
            }
            try {
                MirrorInvoiceApprovalId.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("mirror invoice approval id failed: " + failure.getMessage());
            }
            try {
                CarryMileageClaimCalculationMessage.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("carry mileage claim calculation message failed: " + failure.getMessage());
            }
            try {
                ReplayInvoiceTemplateOptionsStatus.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("replay invoice template options status failed: " + failure.getMessage());
            }
            try {
                HandOffFiscalPeriodExportId.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("hand off fiscal period export id failed: " + failure.getMessage());
            }
            try {
                BackfillRepaymentId.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("backfill repayment id failed: " + failure.getMessage());
            }
            try {
                ExportPolicyId.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("export policy id failed: " + failure.getMessage());
            }
            try {
                SyncCustomersToken.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("sync customers token failed: " + failure.getMessage());
            }
            try {
                ForwardLineageNodesStatus.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("forward lineage nodes status failed: " + failure.getMessage());
            }
            try {
                RouteCarePlanId.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("route care plan id failed: " + failure.getMessage());
            }
            try {
                ReplayPoliciesStatus.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("replay policies status failed: " + failure.getMessage());
            }
            try {
                PushUnderwritingStatus.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("push underwriting status failed: " + failure.getMessage());
            }
            try {
                CarryForecastCode.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("carry forecast code failed: " + failure.getMessage());
            }
            try {
                CarryEInvoiceMessage.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("carry e invoice message failed: " + failure.getMessage());
            }
            try {
                SettlePreferenceRatesMessage.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("settle preference rates message failed: " + failure.getMessage());
            }
            try {
                SyncAuditEventId.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("sync audit event id failed: " + failure.getMessage());
            }
            try {
                MirrorStatementsId.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("mirror statements id failed: " + failure.getMessage());
            }
            try {
                ReplayShiftStatus.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("replay shift status failed: " + failure.getMessage());
            }
            try {
                RouteExpenseReportWorkflowMessage.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("route expense report workflow message failed: " + failure.getMessage());
            }
        } finally {
            mesh.shutdown();
        }
        if (failed > 0) {
            System.exit(1);
        }
    }
}
