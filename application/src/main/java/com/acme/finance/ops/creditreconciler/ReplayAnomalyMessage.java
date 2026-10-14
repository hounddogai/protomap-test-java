package com.acme.finance.ops.creditreconciler;

import com.acme.accounting.v1.AccrualQueryServiceGrpc;
import com.acme.accounting.v1.BrowseAccrualsRequest;
import com.acme.anomalies.v1.AnomalyServiceGrpc;
import com.acme.anomalies.v1.CreateAnomalyRequest;
import com.acme.billing.v1.Dunning;
import com.acme.billing.v1.DunningValidationServiceGrpc;
import com.acme.billing.v1.LintDunningsRequest;
import com.acme.collections.v1.LookupPaymentPromiseRequest;
import com.acme.collections.v1.PaymentPromiseQueryServiceGrpc;
import com.acme.common.v1.PageRequest;
import com.acme.finance.platform.ChannelRegistry;
import java.util.Map;

/** Reads acme.anomalies.v1.AnomalyService/CreateAnomaly and hands what it keeps to the writer of its kind. */
final class ReplayAnomalyMessage {
    private ReplayAnomalyMessage() {}

    /** What the job keeps of each CreateAnomaly response. */
    record Fields(String message, String status, String anomalyId, String subject) {}

    /** Where the job hands each row. */
    interface Writer {
        void write(Fields row);
    }

    /** Hands rows to acme.billing.v1.DunningValidationService. */
    static final class DunningValidationWriter implements Writer {
        private final DunningValidationServiceGrpc.DunningValidationServiceBlockingStub stub;

        DunningValidationWriter(ChannelRegistry channels) {
            this.stub = DunningValidationServiceGrpc.newBlockingStub(channels.lookup("acme.billing.v1.DunningValidationService"));
        }

        @Override
        public void write(Fields row) {
            stub.lintDunnings(LintDunningsRequest.newBuilder()
                    .setDunningId(row.status())
                    .setDetails(LintDunningsRequest.Details.newBuilder().setLocale(row.anomalyId()))
                    .setDunning(Dunning.newBuilder().setSubject(row.message()))
                    .build());
        }
    }

    /** Passes rows to acme.accounting.v1.AccrualQueryService. */
    static final class AccrualQueryWriter implements Writer {
        private final AccrualQueryServiceGrpc.AccrualQueryServiceBlockingStub stub;

        AccrualQueryWriter(ChannelRegistry channels) {
            this.stub = AccrualQueryServiceGrpc.newBlockingStub(channels.lookup("acme.accounting.v1.AccrualQueryService"));
        }

        @Override
        public void write(Fields row) {
            stub.browseAccruals(BrowseAccrualsRequest.newBuilder()
                    .setPage(PageRequest.newBuilder().setPageToken(row.subject()))
                    .build());
        }
    }

    /** Passes rows to acme.collections.v1.PaymentPromiseQueryService. */
    static final class PaymentPromiseQueryWriter implements Writer {
        private final PaymentPromiseQueryServiceGrpc.PaymentPromiseQueryServiceBlockingStub stub;

        PaymentPromiseQueryWriter(ChannelRegistry channels) {
            this.stub = PaymentPromiseQueryServiceGrpc.newBlockingStub(channels.lookup("acme.collections.v1.PaymentPromiseQueryService"));
        }

        @Override
        public void write(Fields row) {
            stub.lookupPaymentPromise(LookupPaymentPromiseRequest.newBuilder()
                    .setPaymentPromiseId(row.subject())
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var reader = AnomalyServiceGrpc.newBlockingStub(channels.lookup("acme.anomalies.v1.AnomalyService"));
        var found = reader.createAnomaly(CreateAnomalyRequest.newBuilder().setRequestId("live-replay-anomaly-message").build());
        Fields row = new Fields(
                found.getResult().getMessage(),
                found.getResult().getStatus(),
                found.getAnomaly().getAnomalyId(),
                found.getAnomaly().getSubject());
        Map<String, Writer> registry = Map.of(
                "dunning-validation", new DunningValidationWriter(channels),
                "accrual-query", new AccrualQueryWriter(channels),
                "payment-promise-query", new PaymentPromiseQueryWriter(channels));
        registry.get("payment-promise-query").write(row);
    }
}
