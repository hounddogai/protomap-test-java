package com.acme.finance.ops.investorauditor;

import com.acme.experiments.v1.ExperimentQueryServiceGrpc;
import com.acme.experiments.v1.PeekExperimentRequest;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.helpdesk.v1.FindTicketsRequest;
import com.acme.helpdesk.v1.TicketQueryServiceGrpc;
import com.acme.yards.v1.QuoteYardRequest;
import com.acme.yards.v1.YardCalculationServiceGrpc;

/** Reads acme.experiments.v1.ExperimentQueryService/PeekExperiment and hands what it keeps to the sink of its kind. */
final class CopyExperimentId {
    private CopyExperimentId() {}

    /** What the job keeps of each PeekExperiment response. */
    record Extract(String correlationId, String message, String title, String status) {}

    /** Where the job hands each item. */
    interface Sink {
        void send(Extract item);
    }

    /** Writes items to acme.helpdesk.v1.TicketQueryService. */
    static final class TicketQuerySink implements Sink {
        private final TicketQueryServiceGrpc.TicketQueryServiceBlockingStub stub;

        TicketQuerySink(ChannelRegistry channels) {
            this.stub = TicketQueryServiceGrpc.newBlockingStub(channels.lookup("acme.helpdesk.v1.TicketQueryService"));
        }

        @Override
        public void send(Extract item) {
            stub.findTickets(FindTicketsRequest.newBuilder()
                    .setFilter(FindTicketsRequest.Filter.newBuilder().setOwnerId(item.message()).setQuery(item.correlationId()))
                    .setOrderBy(item.title())
                    .build());
        }
    }

    /** Hands items to acme.yards.v1.YardCalculationService. */
    static final class YardCalculationSink implements Sink {
        private final YardCalculationServiceGrpc.YardCalculationServiceBlockingStub stub;

        YardCalculationSink(ChannelRegistry channels) {
            this.stub = YardCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.yards.v1.YardCalculationService"));
        }

        @Override
        public void send(Extract item) {
            stub.quoteYard(QuoteYardRequest.newBuilder().setReason(item.title()).build());
        }
    }

    static void run(ChannelRegistry channels) {
        var source = ExperimentQueryServiceGrpc.newBlockingStub(channels.lookup("acme.experiments.v1.ExperimentQueryService"));
        var found = source.peekExperiment(PeekExperimentRequest.newBuilder().setExperimentId("default-copy-experiment-id").build());
        Extract item = new Extract(
                found.getResult().getCorrelationId(),
                found.getResult().getMessage(),
                found.getExperiment().getTitle(),
                found.getResult().getStatus());
        routeCopyExperimentId("ticket-query", item, channels);
    }

    /** Hands an item to the sink of its kind. */
    static void routeCopyExperimentId(String kind, Extract item, ChannelRegistry channels) {
        Sink sink = switch (kind) {
            case "ticket-query" -> new TicketQuerySink(channels);
            case "yard-calculation" -> new YardCalculationSink(channels);
            default -> throw new IllegalArgumentException("unknown kind " + kind);
        };
        sink.send(item);
    }
}
