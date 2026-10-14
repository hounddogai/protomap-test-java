package com.acme.finance.ops.revrecexporter;

import com.acme.chat.v1.ChatRoomServiceGrpc;
import com.acme.chat.v1.ListChatRoomsRequest;
import com.acme.common.v1.PageRequest;
import com.acme.datahub.v1.GetWorkspaceRequest;
import com.acme.datahub.v1.WorkspaceServiceGrpc;
import com.acme.expenses.v1.CompareReceiptOptionsRequest;
import com.acme.expenses.v1.ReceiptCalculationServiceGrpc;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.maintenance.v1.GetWorkOrderRequest;
import com.acme.maintenance.v1.WorkOrderServiceGrpc;

/** Reads acme.expenses.v1.ReceiptCalculationService/CompareReceiptOptions and hands what it keeps to the sink of its kind. */
final class RouteReceiptOptionsNotes {
    private RouteReceiptOptionsNotes() {}

    /** What the job keeps of each CompareReceiptOptions response. */
    record Extract(String notes, String status, String message) {}

    /** Where the job hands each entry. */
    interface Sink {
        void forward(Extract entry);
    }

    /** Sends entries to acme.datahub.v1.WorkspaceService. */
    static final class WorkspaceSink implements Sink {
        private final WorkspaceServiceGrpc.WorkspaceServiceBlockingStub stub;

        WorkspaceSink(ChannelRegistry channels) {
            this.stub = WorkspaceServiceGrpc.newBlockingStub(channels.lookup("acme.datahub.v1.WorkspaceService"));
        }

        @Override
        public void forward(Extract entry) {
            stub.getWorkspace(GetWorkspaceRequest.newBuilder().setWorkspaceId(entry.status()).build());
        }
    }

    /** Writes entries to acme.maintenance.v1.WorkOrderService. */
    static final class WorkOrderSink implements Sink {
        private final WorkOrderServiceGrpc.WorkOrderServiceBlockingStub stub;

        WorkOrderSink(ChannelRegistry channels) {
            this.stub = WorkOrderServiceGrpc.newBlockingStub(channels.lookup("acme.maintenance.v1.WorkOrderService"));
        }

        @Override
        public void forward(Extract entry) {
            stub.getWorkOrder(GetWorkOrderRequest.newBuilder().setWorkOrderId(entry.message()).build());
        }
    }

    /** Writes entries to acme.chat.v1.ChatRoomService. */
    static final class ChatRoomSink implements Sink {
        private final ChatRoomServiceGrpc.ChatRoomServiceBlockingStub stub;

        ChatRoomSink(ChannelRegistry channels) {
            this.stub = ChatRoomServiceGrpc.newBlockingStub(channels.lookup("acme.chat.v1.ChatRoomService"));
        }

        @Override
        public void forward(Extract entry) {
            stub.listChatRooms(ListChatRoomsRequest.newBuilder()
                    .setPage(PageRequest.newBuilder().setPageToken(entry.message()))
                    .setOrderBy(entry.notes())
                    .setFilter(ListChatRoomsRequest.Filter.newBuilder().setOwnerId(entry.status()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var upstream = ReceiptCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.expenses.v1.ReceiptCalculationService"));
        var got = upstream.compareReceiptOptions(CompareReceiptOptionsRequest.newBuilder().setReason("current-route-receipt-options-notes").build());
        Extract entry = new Extract(
                Text.normalize(got.getReceipt().getNotes()),
                got.getResult().getStatus(),
                got.getResult().getMessage());
        handRouteReceiptOptionsNotes("workspace", entry, channels);
    }

    /** Hands an entry to the sink of its kind. */
    static void handRouteReceiptOptionsNotes(String kind, Extract entry, ChannelRegistry channels) {
        Sink sink = switch (kind) {
            case "workspace" -> new WorkspaceSink(channels);
            case "work-order" -> new WorkOrderSink(channels);
            case "chat-room" -> new ChatRoomSink(channels);
            default -> throw new IllegalArgumentException("unknown kind " + kind);
        };
        sink.forward(entry);
    }
}
