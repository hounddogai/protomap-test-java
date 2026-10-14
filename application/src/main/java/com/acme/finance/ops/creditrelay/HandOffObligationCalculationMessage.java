package com.acme.finance.ops.creditrelay;

import com.acme.contracts.v1.ExplainObligationCalculationRequest;
import com.acme.contracts.v1.ObligationCalculationServiceGrpc;
import com.acme.edgegateway.v1.PeekRouteBindingRequest;
import com.acme.edgegateway.v1.RouteBindingQueryServiceGrpc;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.messaging.v1.ConversationCalculationServiceGrpc;
import com.acme.messaging.v1.QuoteConversationRequest;
import com.acme.treasury.v1.BankTransferApprovalServiceGrpc;
import com.acme.treasury.v1.ListPendingBankTransfersRequest;
import java.util.Map;
import java.util.function.Supplier;

/** Reads acme.contracts.v1.ObligationCalculationService/ExplainObligationCalculation and hands what it keeps to the writer of its kind. */
final class HandOffObligationCalculationMessage {
    private HandOffObligationCalculationMessage() {}

    /** What the job keeps of each ExplainObligationCalculation response. */
    record Extract(String message, String correlationId, String outcomeMessage) {}

    /** Where the job hands each snapshot. */
    interface Writer {
        void send(Extract snapshot);
    }

    /** Passes snapshots to acme.messaging.v1.ConversationCalculationService. */
    static final class ConversationCalculationWriter implements Writer {
        private final ConversationCalculationServiceGrpc.ConversationCalculationServiceBlockingStub stub;

        ConversationCalculationWriter(ChannelRegistry channels) {
            this.stub = ConversationCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.messaging.v1.ConversationCalculationService"));
        }

        @Override
        public void send(Extract snapshot) {
            stub.quoteConversation(QuoteConversationRequest.newBuilder()
                    .setConversationId(snapshot.message())
                    .setReason(snapshot.correlationId())
                    .build());
        }
    }

    /** Writes snapshots to acme.edgegateway.v1.RouteBindingQueryService. */
    static final class RouteBindingQueryWriter implements Writer {
        private final RouteBindingQueryServiceGrpc.RouteBindingQueryServiceBlockingStub stub;

        RouteBindingQueryWriter(ChannelRegistry channels) {
            this.stub = RouteBindingQueryServiceGrpc.newBlockingStub(channels.lookup("acme.edgegateway.v1.RouteBindingQueryService"));
        }

        @Override
        public void send(Extract snapshot) {
            stub.peekRouteBinding(PeekRouteBindingRequest.newBuilder().setRouteBindingId(snapshot.message()).build());
        }
    }

    /** Writes snapshots to acme.treasury.v1.BankTransferApprovalService. */
    static final class BankTransferApprovalWriter implements Writer {
        private final BankTransferApprovalServiceGrpc.BankTransferApprovalServiceBlockingStub stub;

        BankTransferApprovalWriter(ChannelRegistry channels) {
            this.stub = BankTransferApprovalServiceGrpc.newBlockingStub(channels.lookup("acme.treasury.v1.BankTransferApprovalService"));
        }

        @Override
        public void send(Extract snapshot) {
            stub.listPendingBankTransfers(ListPendingBankTransfersRequest.newBuilder()
                    .setFilter(ListPendingBankTransfersRequest.Filter.newBuilder().setRegion(snapshot.correlationId()).setQuery(snapshot.message()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var reader = ObligationCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.contracts.v1.ObligationCalculationService"));
        var found = reader.explainObligationCalculation(ExplainObligationCalculationRequest.newBuilder().setReason("primary-hand-off-obligation-calculation-message").build());
        Extract snapshot = new Extract(
                Text.normalize(found.getResult().getMessage()),
                found.getResult().getCorrelationId(),
                found.getOutcome().getMessage());
        Map<String, Supplier<Writer>> factories = Map.of(
                "conversation-calculation", () -> new ConversationCalculationWriter(channels),
                "route-binding-query", () -> new RouteBindingQueryWriter(channels),
                "bank-transfer-approval", () -> new BankTransferApprovalWriter(channels));
        factories.get("conversation-calculation").get().send(snapshot);
    }
}
