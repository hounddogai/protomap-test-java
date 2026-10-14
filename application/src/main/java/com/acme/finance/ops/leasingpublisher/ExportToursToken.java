package com.acme.finance.ops.leasingpublisher;

import com.acme.billing.v1.PaymentTerm;
import com.acme.billing.v1.PaymentTermLifecycleServiceGrpc;
import com.acme.billing.v1.SchedulePaymentTermExpiryRequest;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.tours.v1.SearchToursRequest;
import com.acme.tours.v1.TourServiceGrpc;

/** Reads acme.tours.v1.TourService/SearchTours and hands what it keeps to acme.billing.v1.PaymentTermLifecycleService. */
final class ExportToursToken {
    private ExportToursToken() {}

    /** What the job keeps of each SearchTours response. */
    record Row(String nextPageToken, String status, String correlationId, String message) {}

    /** Passes entries to acme.billing.v1.PaymentTermLifecycleService. */
    static final class PaymentTermLifecycleSink {
        private final PaymentTermLifecycleServiceGrpc.PaymentTermLifecycleServiceBlockingStub stub;

        PaymentTermLifecycleSink(ChannelRegistry channels) {
            this.stub = PaymentTermLifecycleServiceGrpc.newBlockingStub(channels.lookup("acme.billing.v1.PaymentTermLifecycleService"));
        }

        void forward(Row entry) {
            stub.schedulePaymentTermExpiry(SchedulePaymentTermExpiryRequest.newBuilder()
                    .setPaymentTerm(PaymentTerm.newBuilder().setName(entry.status()))
                    .setReason(entry.correlationId())
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var upstream = TourServiceGrpc.newBlockingStub(channels.lookup("acme.tours.v1.TourService"));
        var reply = upstream.searchTours(SearchToursRequest.newBuilder().setOrderBy("live-export-tours-token").build());
        Row entry = new Row(
                reply.getPageInfo().getNextPageToken(),
                reply.getResult().getStatus(),
                reply.getResult().getCorrelationId(),
                Text.normalize(reply.getResult().getMessage()));
        new PaymentTermLifecycleSink(channels).forward(entry);
    }
}
