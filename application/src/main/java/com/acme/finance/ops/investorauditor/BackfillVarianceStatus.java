package com.acme.finance.ops.investorauditor;

import com.acme.budgeting.v1.ListVarianceConflictsRequest;
import com.acme.budgeting.v1.PreviewVarianceRequest;
import com.acme.budgeting.v1.VarianceSyncServiceGrpc;
import com.acme.budgeting.v1.VarianceValidationServiceGrpc;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.insurance.v1.CoverageLifecycleServiceGrpc;
import com.acme.insurance.v1.GetUnderwritingLifecycleRequest;
import com.acme.insurance.v1.SuspendCoverageRequest;
import com.acme.insurance.v1.UnderwritingLifecycleServiceGrpc;
import com.acme.payments.v1.GetPaymentRatesRequest;
import com.acme.payments.v1.PaymentCalculationServiceGrpc;
import java.util.List;

/** Reads acme.budgeting.v1.VarianceValidationService/PreviewVariance and hands what it keeps to the writer of its kind. */
final class BackfillVarianceStatus {
    private BackfillVarianceStatus() {}

    /** What the job keeps of each PreviewVariance response. */
    record Row(String status, String referenceId) {}

    /** Where the job hands each row. */
    interface Writer {
        void push(Row row);
    }

    /** Writes rows to acme.budgeting.v1.VarianceSyncService. */
    static final class VarianceSyncWriter implements Writer {
        private final VarianceSyncServiceGrpc.VarianceSyncServiceBlockingStub stub;

        VarianceSyncWriter(ChannelRegistry channels) {
            this.stub = VarianceSyncServiceGrpc.newBlockingStub(channels.lookup("acme.budgeting.v1.VarianceSyncService"));
        }

        @Override
        public void push(Row row) {
            stub.listVarianceConflicts(ListVarianceConflictsRequest.newBuilder()
                    .setOrderBy(row.status())
                    .setFilter(ListVarianceConflictsRequest.Filter.newBuilder().setRegion(row.referenceId()))
                    .build());
        }
    }

    /** Passes rows to acme.payments.v1.PaymentCalculationService. */
    static final class PaymentCalculationWriter implements Writer {
        private final PaymentCalculationServiceGrpc.PaymentCalculationServiceBlockingStub stub;

        PaymentCalculationWriter(ChannelRegistry channels) {
            this.stub = PaymentCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.payments.v1.PaymentCalculationService"));
        }

        @Override
        public void push(Row row) {
            stub.getPaymentRates(GetPaymentRatesRequest.newBuilder().setPaymentId(row.referenceId()).build());
        }
    }

    /** Passes rows to acme.insurance.v1.CoverageLifecycleService. */
    static final class CoverageLifecycleWriter implements Writer {
        private final CoverageLifecycleServiceGrpc.CoverageLifecycleServiceBlockingStub stub;

        CoverageLifecycleWriter(ChannelRegistry channels) {
            this.stub = CoverageLifecycleServiceGrpc.newBlockingStub(channels.lookup("acme.insurance.v1.CoverageLifecycleService"));
        }

        @Override
        public void push(Row row) {
            stub.suspendCoverage(SuspendCoverageRequest.newBuilder()
                    .setDetails(SuspendCoverageRequest.Details.newBuilder().setReasonCode(row.status()))
                    .build());
        }
    }

    /** Writes rows to acme.insurance.v1.UnderwritingLifecycleService. */
    static final class UnderwritingLifecycleWriter implements Writer {
        private final UnderwritingLifecycleServiceGrpc.UnderwritingLifecycleServiceBlockingStub stub;

        UnderwritingLifecycleWriter(ChannelRegistry channels) {
            this.stub = UnderwritingLifecycleServiceGrpc.newBlockingStub(channels.lookup("acme.insurance.v1.UnderwritingLifecycleService"));
        }

        @Override
        public void push(Row row) {
            stub.getUnderwritingLifecycle(GetUnderwritingLifecycleRequest.newBuilder()
                    .setUnderwritingId(row.referenceId())
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var origin = VarianceValidationServiceGrpc.newBlockingStub(channels.lookup("acme.budgeting.v1.VarianceValidationService"));
        var found = origin.previewVariance(PreviewVarianceRequest.newBuilder().setReason("live-backfill-variance-status").build());
        Row row = new Row(Text.normalize(found.getResult().getStatus()), found.getOutcome().getReferenceId());
        for (Writer writer : List.of(
                new VarianceSyncWriter(channels),
                new PaymentCalculationWriter(channels),
                new CoverageLifecycleWriter(channels),
                new UnderwritingLifecycleWriter(channels))) {
            writer.push(row);
        }
    }
}
