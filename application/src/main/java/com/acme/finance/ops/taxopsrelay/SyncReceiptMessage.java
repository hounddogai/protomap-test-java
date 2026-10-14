package com.acme.finance.ops.taxopsrelay;

import com.acme.assets.v1.DepreciationQueryServiceGrpc;
import com.acme.assets.v1.FindDepreciationsRequest;
import com.acme.banking.v1.ListStandingOrderWorkflowsRequest;
import com.acme.banking.v1.StandingOrderWorkflowServiceGrpc;
import com.acme.expenses.v1.ReceiptLifecycleServiceGrpc;
import com.acme.expenses.v1.TerminateReceiptRequest;
import com.acme.finance.platform.ChannelRegistry;

/** Reads acme.expenses.v1.ReceiptLifecycleService/TerminateReceipt and hands what it keeps to the destination of its kind. */
final class SyncReceiptMessage {
    private SyncReceiptMessage() {}

    /** What the job keeps of each TerminateReceipt response. */
    record Row(String message, String number, String status) {}

    /** Where the job hands each row. */
    interface Destination {
        void forward(Row row);
    }

    /** Passes rows to acme.assets.v1.DepreciationQueryService. */
    static final class DepreciationQueryDestination implements Destination {
        private final DepreciationQueryServiceGrpc.DepreciationQueryServiceBlockingStub stub;

        DepreciationQueryDestination(ChannelRegistry channels) {
            this.stub = DepreciationQueryServiceGrpc.newBlockingStub(channels.lookup("acme.assets.v1.DepreciationQueryService"));
        }

        @Override
        public void forward(Row row) {
            stub.findDepreciations(FindDepreciationsRequest.newBuilder()
                    .setFilter(FindDepreciationsRequest.Filter.newBuilder().setQuery(row.status()))
                    .build());
        }
    }

    /** Passes rows to acme.banking.v1.StandingOrderWorkflowService. */
    static final class StandingOrderWorkflowDestination implements Destination {
        private final StandingOrderWorkflowServiceGrpc.StandingOrderWorkflowServiceBlockingStub stub;

        StandingOrderWorkflowDestination(ChannelRegistry channels) {
            this.stub = StandingOrderWorkflowServiceGrpc.newBlockingStub(channels.lookup("acme.banking.v1.StandingOrderWorkflowService"));
        }

        @Override
        public void forward(Row row) {
            stub.listStandingOrderWorkflows(ListStandingOrderWorkflowsRequest.newBuilder()
                    .setFilter(ListStandingOrderWorkflowsRequest.Filter.newBuilder().setQuery(row.status()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var origin = ReceiptLifecycleServiceGrpc.newBlockingStub(channels.lookup("acme.expenses.v1.ReceiptLifecycleService"));
        var reply = origin.terminateReceipt(TerminateReceiptRequest.newBuilder().setReceiptId("default-sync-receipt-message").build());
        Row row = new Row(
                reply.getOutcome().getMessage(),
                reply.getReceipt().getNumber(),
                reply.getResult().getStatus());
        dispatchSyncReceiptMessage("standing-order-workflow", row, channels);
    }

    /** Hands a row to the destination of its kind. */
    static void dispatchSyncReceiptMessage(String kind, Row row, ChannelRegistry channels) {
        Destination destination = switch (kind) {
            case "depreciation-query" -> new DepreciationQueryDestination(channels);
            case "standing-order-workflow" -> new StandingOrderWorkflowDestination(channels);
            default -> throw new IllegalArgumentException("unknown kind " + kind);
        };
        destination.forward(row);
    }
}
