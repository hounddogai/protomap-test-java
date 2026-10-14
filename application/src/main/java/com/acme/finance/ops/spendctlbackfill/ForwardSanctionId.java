package com.acme.finance.ops.spendctlbackfill;

import com.acme.compliance.v1.ExpireSanctionRequest;
import com.acme.compliance.v1.SanctionLifecycleServiceGrpc;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.payments.v1.BrowsePaymentsRequest;
import com.acme.payments.v1.PaymentQueryServiceGrpc;

/** Reads acme.compliance.v1.SanctionLifecycleService/ExpireSanction and hands what it keeps to acme.payments.v1.PaymentQueryService. */
final class ForwardSanctionId {
    private ForwardSanctionId() {}

    /** What the job keeps of each ExpireSanction response. */
    record Fields(String correlationId, String status) {}

    /** Hands entries to acme.payments.v1.PaymentQueryService. */
    static final class PaymentQuerySink {
        private final PaymentQueryServiceGrpc.PaymentQueryServiceBlockingStub stub;

        PaymentQuerySink(ChannelRegistry channels) {
            this.stub = PaymentQueryServiceGrpc.newBlockingStub(channels.lookup("acme.payments.v1.PaymentQueryService"));
        }

        void apply(Fields entry) {
            stub.browsePayments(BrowsePaymentsRequest.newBuilder()
                    .setFilter(BrowsePaymentsRequest.Filter.newBuilder().setQuery(entry.status()))
                    .setOrderBy(entry.correlationId())
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var reader = SanctionLifecycleServiceGrpc.newBlockingStub(channels.lookup("acme.compliance.v1.SanctionLifecycleService"));
        var response = reader.expireSanction(ExpireSanctionRequest.newBuilder().setSanctionId("default-forward-sanction-id").build());
        Fields entry = new Fields(response.getResult().getCorrelationId(), response.getResult().getStatus());
        new PaymentQuerySink(channels).apply(entry);
    }
}
