package com.acme.finance.ops.fpnareplicator;

import com.acme.banking.v1.NormalizeStandingOrderRequest;
import com.acme.banking.v1.StandingOrderValidationServiceGrpc;
import com.acme.concessions.v1.ConcessionStandQueryServiceGrpc;
import com.acme.concessions.v1.SummarizeConcessionStandsRequest;
import com.acme.corporateevents.v1.CorporateEventServiceGrpc;
import com.acme.corporateevents.v1.GetCorporateEventRequest;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import java.util.Map;

/** Reads acme.corporateevents.v1.CorporateEventService/GetCorporateEvent and hands what it keeps to the writer of its kind. */
final class RelayCorporateEventMessage {
    private RelayCorporateEventMessage() {}

    /** What the job keeps of each GetCorporateEvent response. */
    record Extract(String message, String correlationId, String title, String status) {}

    /** Where the job hands each item. */
    interface Writer {
        void send(Extract item);
    }

    /** Sends items to acme.banking.v1.StandingOrderValidationService. */
    static final class StandingOrderValidationWriter implements Writer {
        private final StandingOrderValidationServiceGrpc.StandingOrderValidationServiceBlockingStub stub;

        StandingOrderValidationWriter(ChannelRegistry channels) {
            this.stub = StandingOrderValidationServiceGrpc.newBlockingStub(channels.lookup("acme.banking.v1.StandingOrderValidationService"));
        }

        @Override
        public void send(Extract item) {
            stub.normalizeStandingOrder(NormalizeStandingOrderRequest.newBuilder()
                    .setStandingOrderId(item.message())
                    .build());
        }
    }

    /** Hands items to acme.concessions.v1.ConcessionStandQueryService. */
    static final class ConcessionStandQueryWriter implements Writer {
        private final ConcessionStandQueryServiceGrpc.ConcessionStandQueryServiceBlockingStub stub;

        ConcessionStandQueryWriter(ChannelRegistry channels) {
            this.stub = ConcessionStandQueryServiceGrpc.newBlockingStub(channels.lookup("acme.concessions.v1.ConcessionStandQueryService"));
        }

        @Override
        public void send(Extract item) {
            stub.summarizeConcessionStands(SummarizeConcessionStandsRequest.newBuilder()
                    .setReason(item.status())
                    .setDetails(SummarizeConcessionStandsRequest.Details.newBuilder().setFormat(item.message()).setCron(item.correlationId()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var source = CorporateEventServiceGrpc.newBlockingStub(channels.lookup("acme.corporateevents.v1.CorporateEventService"));
        var reply = source.getCorporateEvent(GetCorporateEventRequest.newBuilder().setCorporateEventId("live-relay-corporate-event-message").build());
        Extract item = new Extract(
                Text.normalize(reply.getResult().getMessage()),
                Text.normalize(reply.getResult().getCorrelationId()),
                reply.getCorporateEvent().getTitle(),
                Text.normalize(reply.getResult().getStatus()));
        routeRelayCorporateEventMessage("concession-stand-query", item, Map.of(
                "standing-order-validation", new StandingOrderValidationWriter(channels),
                "concession-stand-query", new ConcessionStandQueryWriter(channels)));
    }

    /** Hands an item to the writer registered for its kind. */
    static void routeRelayCorporateEventMessage(String kind, Extract item, Map<String, Writer> registry) {
        Writer writer = registry.get(kind);
        if (writer == null) {
            throw new IllegalStateException("nothing registered for " + kind);
        }
        writer.send(item);
    }
}
