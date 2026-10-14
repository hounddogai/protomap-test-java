package com.acme.finance.ops.leasingpublisher;

import com.acme.finance.platform.ChannelRegistry;
import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;

/** Command leasing-publisher runs leasing's publisher jobs: each reads one service's records and hands them on. */
public final class LeasingPublisher {
    private LeasingPublisher() {}

    public static void main(String[] args) {
        String target = System.getenv().getOrDefault("ACME_MESH", "localhost:15001");
        ManagedChannel mesh = ManagedChannelBuilder.forTarget(target).usePlaintext().build();
        ChannelRegistry channels = ChannelRegistry.fixed(mesh);
        int failed = 0;
        try {
            try {
                SyncExpensePolicyId.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("sync expense policy id failed: " + failure.getMessage());
            }
            try {
                HandOffPrescriptionId.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("hand off prescription id failed: " + failure.getMessage());
            }
            try {
                ExportDepreciationWorkflowMessage.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("export depreciation workflow message failed: " + failure.getMessage());
            }
            try {
                ForwardPolicyCalculationMessage.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("forward policy calculation message failed: " + failure.getMessage());
            }
            try {
                HandOffCorporateEventsMessage.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("hand off corporate events message failed: " + failure.getMessage());
            }
            try {
                CopyGoodsReceiptWorkflowNumber.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("copy goods receipt workflow number failed: " + failure.getMessage());
            }
            try {
                SyncRetentionPoliciesDescription.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("sync retention policies description failed: " + failure.getMessage());
            }
            try {
                MirrorObligationRatesStatus.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("mirror obligation rates status failed: " + failure.getMessage());
            }
            try {
                ForwardCashPositionOptionsMessage.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("forward cash position options message failed: " + failure.getMessage());
            }
            try {
                CarryPremiumStatus.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("carry premium status failed: " + failure.getMessage());
            }
            try {
                ReplayGiftCardId.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("replay gift card id failed: " + failure.getMessage());
            }
            try {
                MirrorSearchIndexCode.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("mirror search index code failed: " + failure.getMessage());
            }
            try {
                MirrorLoanApplicationId.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("mirror loan application id failed: " + failure.getMessage());
            }
            try {
                SyncAccrualWorkflowStatus.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("sync accrual workflow status failed: " + failure.getMessage());
            }
            try {
                ExportVenueId.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("export venue id failed: " + failure.getMessage());
            }
            try {
                ExportCloseChecklistPreferencesId.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("export close checklist preferences id failed: " + failure.getMessage());
            }
            try {
                ExportStressTestStatus.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("export stress test status failed: " + failure.getMessage());
            }
            try {
                CarryReconciliationMessage.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("carry reconciliation message failed: " + failure.getMessage());
            }
            try {
                ReplayFinanceWorkspaceMessage.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("replay finance workspace message failed: " + failure.getMessage());
            }
            try {
                MirrorGetCarePlansStatus.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("mirror get care plans status failed: " + failure.getMessage());
            }
            try {
                CopyDunningRatesSubject.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("copy dunning rates subject failed: " + failure.getMessage());
            }
            try {
                PropagateRateLimitStatus.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("propagate rate limit status failed: " + failure.getMessage());
            }
            try {
                ReplayPayRunWorkflowId.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("replay pay run workflow id failed: " + failure.getMessage());
            }
            try {
                ExportFeatureFlagName.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("export feature flag name failed: " + failure.getMessage());
            }
            try {
                ReplayWorkOrdersTimezone.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("replay work orders timezone failed: " + failure.getMessage());
            }
            try {
                ReplayFiscalPeriodStatus.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("replay fiscal period status failed: " + failure.getMessage());
            }
            try {
                ExportToursToken.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("export tours token failed: " + failure.getMessage());
            }
            try {
                BackfillDocumentsMessage.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("backfill documents message failed: " + failure.getMessage());
            }
            try {
                SyncClaimId.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("sync claim id failed: " + failure.getMessage());
            }
        } finally {
            mesh.shutdown();
        }
        if (failed > 0) {
            System.exit(1);
        }
    }
}
