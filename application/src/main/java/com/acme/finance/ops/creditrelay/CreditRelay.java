package com.acme.finance.ops.creditrelay;

import com.acme.finance.platform.ChannelRegistry;
import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;

/** Command credit-relay runs credit's relay jobs: each reads one service's records and hands them on. */
public final class CreditRelay {
    private CreditRelay() {}

    public static void main(String[] args) {
        String target = System.getenv().getOrDefault("ACME_MESH", "localhost:15001");
        ManagedChannel mesh = ManagedChannelBuilder.forTarget(target).usePlaintext().build();
        ChannelRegistry channels = ChannelRegistry.fixed(mesh);
        int failed = 0;
        try {
            try {
                ExportMandateCalculationId.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("export mandate calculation id failed: " + failure.getMessage());
            }
            try {
                MirrorLedgerAccountId.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("mirror ledger account id failed: " + failure.getMessage());
            }
            try {
                PropagateFeatureViewCode.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("propagate feature view code failed: " + failure.getMessage());
            }
            try {
                HandOffObligationCalculationMessage.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("hand off obligation calculation message failed: " + failure.getMessage());
            }
            try {
                BackfillGiftCardsMessage.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("backfill gift cards message failed: " + failure.getMessage());
            }
            try {
                HandOffEInvoiceReportId.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("hand off e invoice report id failed: " + failure.getMessage());
            }
            try {
                ReplayRepaymentApprovalId.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("replay repayment approval id failed: " + failure.getMessage());
            }
            try {
                SettleBroadcastsId.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("settle broadcasts id failed: " + failure.getMessage());
            }
            try {
                ForwardTicketMessage.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("forward ticket message failed: " + failure.getMessage());
            }
            try {
                SyncControlDescription.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("sync control description failed: " + failure.getMessage());
            }
            try {
                HandOffRiskScenariosStatus.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("hand off risk scenarios status failed: " + failure.getMessage());
            }
            try {
                SyncPremiumId.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("sync premium id failed: " + failure.getMessage());
            }
            try {
                BackfillStressTestApprovalMessage.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("backfill stress test approval message failed: " + failure.getMessage());
            }
            try {
                PushHouseholdEligibilityStatus.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("push household eligibility status failed: " + failure.getMessage());
            }
            try {
                ForwardPreferenceImportColumnsId.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("forward preference import columns id failed: " + failure.getMessage());
            }
            try {
                HandOffAdmissionsToken.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("hand off admissions token failed: " + failure.getMessage());
            }
            try {
                CarryDeductionWorkflowsId.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("carry deduction workflows id failed: " + failure.getMessage());
            }
            try {
                ForwardSoftwareLicensesCode.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("forward software licenses code failed: " + failure.getMessage());
            }
            try {
                BackfillCashPositionId.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("backfill cash position id failed: " + failure.getMessage());
            }
            try {
                HandOffTelemetryReadingsId.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("hand off telemetry readings id failed: " + failure.getMessage());
            }
            try {
                CopyCloseChecklistSubscriptionsId.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("copy close checklist subscriptions id failed: " + failure.getMessage());
            }
            try {
                MirrorBoxOfficeSaleNumber.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("mirror box office sale number failed: " + failure.getMessage());
            }
        } finally {
            mesh.shutdown();
        }
        if (failed > 0) {
            System.exit(1);
        }
    }
}
