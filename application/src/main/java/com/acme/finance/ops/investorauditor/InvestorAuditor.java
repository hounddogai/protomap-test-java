package com.acme.finance.ops.investorauditor;

import com.acme.finance.platform.ChannelRegistry;
import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;

/** Command investor-auditor runs investor's auditor jobs: each reads one service's records and hands them on. */
public final class InvestorAuditor {
    private InvestorAuditor() {}

    public static void main(String[] args) {
        String target = System.getenv().getOrDefault("ACME_MESH", "localhost:15001");
        ManagedChannel mesh = ManagedChannelBuilder.forTarget(target).usePlaintext().build();
        ChannelRegistry channels = ChannelRegistry.fixed(mesh);
        int failed = 0;
        try {
            try {
                BackfillAttestationId.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("backfill attestation id failed: " + failure.getMessage());
            }
            try {
                BackfillVarianceStatus.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("backfill variance status failed: " + failure.getMessage());
            }
            try {
                HandOffDunningLifecycleMessage.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("hand off dunning lifecycle message failed: " + failure.getMessage());
            }
            try {
                BackfillClaimId.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("backfill claim id failed: " + failure.getMessage());
            }
            try {
                CopyCustomersTimezone.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("copy customers timezone failed: " + failure.getMessage());
            }
            try {
                ForwardCustomerCalculationMessage.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("forward customer calculation message failed: " + failure.getMessage());
            }
            try {
                ExportFulfillmentId.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("export fulfillment id failed: " + failure.getMessage());
            }
            try {
                ExportPolicyMessage.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("export policy message failed: " + failure.getMessage());
            }
            try {
                SettleAccrualWorkflowMessage.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("settle accrual workflow message failed: " + failure.getMessage());
            }
            try {
                SyncAdmissionStatus.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("sync admission status failed: " + failure.getMessage());
            }
            try {
                ForwardAppointmentsStatus.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("forward appointments status failed: " + failure.getMessage());
            }
            try {
                PropagateHouseholdMessage.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("propagate household message failed: " + failure.getMessage());
            }
            try {
                SyncAttestationNumber.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("sync attestation number failed: " + failure.getMessage());
            }
            try {
                PushGetTelemetryReadingsId.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("push get telemetry readings id failed: " + failure.getMessage());
            }
            try {
                PropagateVarianceStatus.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("propagate variance status failed: " + failure.getMessage());
            }
            try {
                CopyDisposalSubject.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("copy disposal subject failed: " + failure.getMessage());
            }
            try {
                CopyExperimentId.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("copy experiment id failed: " + failure.getMessage());
            }
            try {
                PropagateBenefitPlansId.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("propagate benefit plans id failed: " + failure.getMessage());
            }
            try {
                CarrySearchIndexStatus.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("carry search index status failed: " + failure.getMessage());
            }
            try {
                BackfillLabelingTaskMessage.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("backfill labeling task message failed: " + failure.getMessage());
            }
            try {
                CopyExposureWorkflowCode.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("copy exposure workflow code failed: " + failure.getMessage());
            }
            try {
                SyncInvoiceWorkflowStatus.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("sync invoice workflow status failed: " + failure.getMessage());
            }
            try {
                CarryExpensePolicyReportId.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("carry expense policy report id failed: " + failure.getMessage());
            }
            try {
                PushPendingDeductionsId.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("push pending deductions id failed: " + failure.getMessage());
            }
            try {
                CopyFeatureViewsId.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("copy feature views id failed: " + failure.getMessage());
            }
            try {
                RelayCustomerSegmentConflictMessage.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("relay customer segment conflict message failed: " + failure.getMessage());
            }
            try {
                MirrorMandateDecisionId.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("mirror mandate decision id failed: " + failure.getMessage());
            }
            try {
                RelaySecretsToken.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("relay secrets token failed: " + failure.getMessage());
            }
            try {
                BackfillAuditEventWatchersMessage.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("backfill audit event watchers message failed: " + failure.getMessage());
            }
            try {
                RouteCollateralId.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("route collateral id failed: " + failure.getMessage());
            }
        } finally {
            mesh.shutdown();
        }
        if (failed > 0) {
            System.exit(1);
        }
    }
}
