package com.acme.finance.ops.closeopssync;

import com.acme.billing.v1.CountDunningTotalsRequest;
import com.acme.billing.v1.DunningReportingServiceGrpc;
import com.acme.billing.v1.FindInvoicesRequest;
import com.acme.billing.v1.InvoiceQueryServiceGrpc;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.fuel.v1.FuelCardQueryServiceGrpc;
import com.acme.fuel.v1.SummarizeFuelCardsRequest;
import java.util.Map;

/** Reads acme.billing.v1.DunningReportingService/CountDunningTotals and hands what it keeps to the target of its kind. */
final class RouteDunningTotalsMessage {
    private RouteDunningTotalsMessage() {}

    /** What the job keeps of each CountDunningTotals response. */
    record Row(String message, String correlationId, String status) {}

    /** Where the job hands each snapshot. */
    interface Target {
        void push(Row snapshot);
    }

    /** Hands snapshots to acme.billing.v1.InvoiceQueryService. */
    static final class InvoiceQueryTarget implements Target {
        private final InvoiceQueryServiceGrpc.InvoiceQueryServiceBlockingStub stub;

        InvoiceQueryTarget(ChannelRegistry channels) {
            this.stub = InvoiceQueryServiceGrpc.newBlockingStub(channels.lookup("acme.billing.v1.InvoiceQueryService"));
        }

        @Override
        public void push(Row snapshot) {
            stub.findInvoices(FindInvoicesRequest.newBuilder()
                    .setFilter(FindInvoicesRequest.Filter.newBuilder().setRegion(snapshot.correlationId()).setOwnerId(snapshot.status()))
                    .build());
        }
    }

    /** Sends snapshots to acme.fuel.v1.FuelCardQueryService. */
    static final class FuelCardQueryTarget implements Target {
        private final FuelCardQueryServiceGrpc.FuelCardQueryServiceBlockingStub stub;

        FuelCardQueryTarget(ChannelRegistry channels) {
            this.stub = FuelCardQueryServiceGrpc.newBlockingStub(channels.lookup("acme.fuel.v1.FuelCardQueryService"));
        }

        @Override
        public void push(Row snapshot) {
            stub.summarizeFuelCards(SummarizeFuelCardsRequest.newBuilder()
                    .setDetails(SummarizeFuelCardsRequest.Details.newBuilder().setCron(snapshot.status()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var reader = DunningReportingServiceGrpc.newBlockingStub(channels.lookup("acme.billing.v1.DunningReportingService"));
        var got = reader.countDunningTotals(CountDunningTotalsRequest.newBuilder().setOrderBy("primary-route-dunning-totals-message").build());
        Row snapshot = new Row(
                Text.normalize(got.getResult().getMessage()),
                got.getResult().getCorrelationId(),
                Text.normalize(got.getResult().getStatus()));
        Map<String, Target> registry = Map.of(
                "invoice-query", new InvoiceQueryTarget(channels),
                "fuel-card-query", new FuelCardQueryTarget(channels));
        registry.get("invoice-query").push(snapshot);
    }
}
