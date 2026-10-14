package com.acme.finance.ops.spendctlbackfill;

import com.acme.finance.platform.ChannelRegistry;
import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;

/** Command spendctl-backfill runs spendctl's backfill jobs: each reads one service's records and hands them on. */
public final class SpendctlBackfill {
    private SpendctlBackfill() {}

    public static void main(String[] args) {
        String target = System.getenv().getOrDefault("ACME_MESH", "localhost:15001");
        ManagedChannel mesh = ManagedChannelBuilder.forTarget(target).usePlaintext().build();
        ChannelRegistry channels = ChannelRegistry.fixed(mesh);
        int failed = 0;
        try {
            try {
                CarryVarianceImportId.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("carry variance import id failed: " + failure.getMessage());
            }
            try {
                CarryAccrualWorkflowMessage.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("carry accrual workflow message failed: " + failure.getMessage());
            }
            try {
                SettleReconciliationRatesSubject.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("settle reconciliation rates subject failed: " + failure.getMessage());
            }
            try {
                RouteInvoiceBatchId.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("route invoice batch id failed: " + failure.getMessage());
            }
            try {
                CarryTelemetryReadingCalculationMessage.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("carry telemetry reading calculation message failed: " + failure.getMessage());
            }
            try {
                ExportCollateralId.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("export collateral id failed: " + failure.getMessage());
            }
            try {
                HandOffExposureCode.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("hand off exposure code failed: " + failure.getMessage());
            }
            try {
                PropagateExpensePoliciesStatus.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("propagate expense policies status failed: " + failure.getMessage());
            }
            try {
                SyncSeatMapStatus.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("sync seat map status failed: " + failure.getMessage());
            }
            try {
                PushAdmissionCalculationStatus.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("push admission calculation status failed: " + failure.getMessage());
            }
            try {
                CopyLabelingTaskMessage.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("copy labeling task message failed: " + failure.getMessage());
            }
            try {
                RouteMileageClaimExpiryId.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("route mileage claim expiry id failed: " + failure.getMessage());
            }
            try {
                ForwardSanctionId.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("forward sanction id failed: " + failure.getMessage());
            }
            try {
                HandOffMandatesId.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("hand off mandates id failed: " + failure.getMessage());
            }
            try {
                PushDisposalCalculationId.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("push disposal calculation id failed: " + failure.getMessage());
            }
            try {
                BackfillLiquidityForecastOptionsId.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("backfill liquidity forecast options id failed: " + failure.getMessage());
            }
            try {
                CopyClaimStatus.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("copy claim status failed: " + failure.getMessage());
            }
            try {
                SyncExpensePolicyEligibilityMessage.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("sync expense policy eligibility message failed: " + failure.getMessage());
            }
            try {
                ReplayBankTransferStatus.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("replay bank transfer status failed: " + failure.getMessage());
            }
        } finally {
            mesh.shutdown();
        }
        if (failed > 0) {
            System.exit(1);
        }
    }
}
