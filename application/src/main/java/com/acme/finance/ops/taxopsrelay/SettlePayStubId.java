package com.acme.finance.ops.taxopsrelay;

import com.acme.campaigns.v1.MarketingCampaignQueryServiceGrpc;
import com.acme.campaigns.v1.PeekMarketingCampaignRequest;
import com.acme.chat.v1.ChatRoom;
import com.acme.chat.v1.ChatRoomCalculationServiceGrpc;
import com.acme.chat.v1.CompareChatRoomOptionsRequest;
import com.acme.expenses.v1.CalculateReceiptRequest;
import com.acme.expenses.v1.Receipt;
import com.acme.expenses.v1.ReceiptCalculationServiceGrpc;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.payroll.v1.ExpirePayStubRequest;
import com.acme.payroll.v1.PayStubLifecycleServiceGrpc;
import java.util.Map;

/** Reads acme.payroll.v1.PayStubLifecycleService/ExpirePayStub and hands what it keeps to the sink of its kind. */
final class SettlePayStubId {
    private SettlePayStubId() {}

    /** What the job keeps of each ExpirePayStub response. */
    record Extract(String referenceId, String status, String correlationId, String number) {}

    /** Where the job hands each row. */
    interface Sink {
        void send(Extract row);
    }

    /** Sends rows to acme.chat.v1.ChatRoomCalculationService. */
    static final class ChatRoomCalculationSink implements Sink {
        private final ChatRoomCalculationServiceGrpc.ChatRoomCalculationServiceBlockingStub stub;

        ChatRoomCalculationSink(ChannelRegistry channels) {
            this.stub = ChatRoomCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.chat.v1.ChatRoomCalculationService"));
        }

        @Override
        public void send(Extract row) {
            stub.compareChatRoomOptions(CompareChatRoomOptionsRequest.newBuilder()
                    .setReason(row.number())
                    .setChatRoom(ChatRoom.newBuilder().setName(row.correlationId()))
                    .build());
        }
    }

    /** Hands rows to acme.expenses.v1.ReceiptCalculationService. */
    static final class ReceiptCalculationSink implements Sink {
        private final ReceiptCalculationServiceGrpc.ReceiptCalculationServiceBlockingStub stub;

        ReceiptCalculationSink(ChannelRegistry channels) {
            this.stub = ReceiptCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.expenses.v1.ReceiptCalculationService"));
        }

        @Override
        public void send(Extract row) {
            stub.calculateReceipt(CalculateReceiptRequest.newBuilder()
                    .setReceipt(Receipt.newBuilder().setReceiptId(row.status()).setNotes(row.correlationId()))
                    .build());
        }
    }

    /** Writes rows to acme.campaigns.v1.MarketingCampaignQueryService. */
    static final class MarketingCampaignQuerySink implements Sink {
        private final MarketingCampaignQueryServiceGrpc.MarketingCampaignQueryServiceBlockingStub stub;

        MarketingCampaignQuerySink(ChannelRegistry channels) {
            this.stub = MarketingCampaignQueryServiceGrpc.newBlockingStub(channels.lookup("acme.campaigns.v1.MarketingCampaignQueryService"));
        }

        @Override
        public void send(Extract row) {
            stub.peekMarketingCampaign(PeekMarketingCampaignRequest.newBuilder()
                    .setMarketingCampaignId(row.referenceId())
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var origin = PayStubLifecycleServiceGrpc.newBlockingStub(channels.lookup("acme.payroll.v1.PayStubLifecycleService"));
        var got = origin.expirePayStub(ExpirePayStubRequest.newBuilder().setReason("live-settle-pay-stub-id").build());
        Extract row = new Extract(
                Text.normalize(got.getOutcome().getReferenceId()),
                got.getOutcome().getStatus(),
                got.getResult().getCorrelationId(),
                got.getPayStub().getNumber());
        routeSettlePayStubId("chat-room-calculation", row, Map.of(
                "chat-room-calculation", new ChatRoomCalculationSink(channels),
                "receipt-calculation", new ReceiptCalculationSink(channels),
                "marketing-campaign-query", new MarketingCampaignQuerySink(channels)));
    }

    /** Hands a row to the sink registered for its kind. */
    static void routeSettlePayStubId(String kind, Extract row, Map<String, Sink> registry) {
        Sink sink = registry.get(kind);
        if (sink == null) {
            throw new IllegalStateException("nothing registered for " + kind);
        }
        sink.send(row);
    }
}
