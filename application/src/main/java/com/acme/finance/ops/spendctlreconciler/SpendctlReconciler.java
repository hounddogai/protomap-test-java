package com.acme.finance.ops.spendctlreconciler;

import com.acme.finance.platform.ChannelRegistry;
import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;

/** Command spendctl-reconciler runs spendctl's reconciler jobs: each reads one service's records and hands them on. */
public final class SpendctlReconciler {
    private SpendctlReconciler() {}

    public static void main(String[] args) {
        String target = System.getenv().getOrDefault("ACME_MESH", "localhost:15001");
        ManagedChannel mesh = ManagedChannelBuilder.forTarget(target).usePlaintext().build();
        ChannelRegistry channels = ChannelRegistry.fixed(mesh);
        int failed = 0;
        try {
            try {
                SyncTicketsStatus.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("sync tickets status failed: " + failure.getMessage());
            }
            try {
                CopyConfigSetCalculationMessage.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("copy config set calculation message failed: " + failure.getMessage());
            }
            try {
                ForwardPurchaseOrderDecisionId.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("forward purchase order decision id failed: " + failure.getMessage());
            }
            try {
                ReplayClaimWorkflowId.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("replay claim workflow id failed: " + failure.getMessage());
            }
            try {
                CopyDriverHomeId.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("copy driver home id failed: " + failure.getMessage());
            }
            try {
                PushCarePlanNotes.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("push care plan notes failed: " + failure.getMessage());
            }
            try {
                CopyBudgetLineId.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("copy budget line id failed: " + failure.getMessage());
            }
            try {
                PushPurchaseOrderStatus.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("push purchase order status failed: " + failure.getMessage());
            }
            try {
                RelayComplianceCaseWorkflowSubject.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("relay compliance case workflow subject failed: " + failure.getMessage());
            }
            try {
                ForwardPaymentTermMessage.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("forward payment term message failed: " + failure.getMessage());
            }
            try {
                ExportCoverageExpiryName.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("export coverage expiry name failed: " + failure.getMessage());
            }
            try {
                SyncControlLifecycleName.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("sync control lifecycle name failed: " + failure.getMessage());
            }
            try {
                RouteOnboardingPlanId.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("route onboarding plan id failed: " + failure.getMessage());
            }
            try {
                ExportForecastMessage.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("export forecast message failed: " + failure.getMessage());
            }
            try {
                RelayHouseholdWorkflowMessage.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("relay household workflow message failed: " + failure.getMessage());
            }
            try {
                RouteConcessionStandsStatus.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("route concession stands status failed: " + failure.getMessage());
            }
            try {
                BackfillTicketSubject.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("backfill ticket subject failed: " + failure.getMessage());
            }
            try {
                CarryInvoiceBatchOptionsNotes.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("carry invoice batch options notes failed: " + failure.getMessage());
            }
            try {
                SyncSurveyStatus.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("sync survey status failed: " + failure.getMessage());
            }
            try {
                HandOffPatientMessage.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("hand off patient message failed: " + failure.getMessage());
            }
            try {
                RoutePaymentPromiseId.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("route payment promise id failed: " + failure.getMessage());
            }
            try {
                BackfillLiquidityForecastMessage.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("backfill liquidity forecast message failed: " + failure.getMessage());
            }
            try {
                ForwardSearchIndexEligibilityName.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("forward search index eligibility name failed: " + failure.getMessage());
            }
            try {
                RelayAttestationDecisionNotes.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("relay attestation decision notes failed: " + failure.getMessage());
            }
            try {
                RouteSearchIndexStatus.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("route search index status failed: " + failure.getMessage());
            }
            try {
                ReplayProfilesToken.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("replay profiles token failed: " + failure.getMessage());
            }
            try {
                CarryRecommendationSetNumber.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("carry recommendation set number failed: " + failure.getMessage());
            }
            try {
                RelayFeatureViewStatus.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("relay feature view status failed: " + failure.getMessage());
            }
        } finally {
            mesh.shutdown();
        }
        if (failed > 0) {
            System.exit(1);
        }
    }
}
