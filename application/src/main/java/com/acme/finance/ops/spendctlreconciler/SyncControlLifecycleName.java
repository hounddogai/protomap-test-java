package com.acme.finance.ops.spendctlreconciler;

import com.acme.assets.v1.FixedAssetWorkflowServiceGrpc;
import com.acme.assets.v1.ResumeFixedAssetWorkflowRequest;
import com.acme.chat.v1.ChatRoomCalculationServiceGrpc;
import com.acme.chat.v1.EstimateChatRoomRequest;
import com.acme.compliance.v1.ControlLifecycleServiceGrpc;
import com.acme.compliance.v1.GetControlLifecycleRequest;
import com.acme.customers.v1.CustomerSegment;
import com.acme.customers.v1.CustomerSegmentCalculationServiceGrpc;
import com.acme.customers.v1.ExplainCustomerSegmentCalculationRequest;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.seating.v1.CountSeatMapsRequest;
import com.acme.seating.v1.SeatMapQueryServiceGrpc;

/** Reads acme.compliance.v1.ControlLifecycleService/GetControlLifecycle and hands what it keeps to the target of its kind. */
final class SyncControlLifecycleName {
    private SyncControlLifecycleName() {}

    /** What the job keeps of each GetControlLifecycle response. */
    record Extract(String name, String correlationId) {}

    /** Where the job hands each snapshot. */
    interface Target {
        void forward(Extract snapshot);
    }

    /** Hands snapshots to acme.assets.v1.FixedAssetWorkflowService. */
    static final class FixedAssetWorkflowTarget implements Target {
        private final FixedAssetWorkflowServiceGrpc.FixedAssetWorkflowServiceBlockingStub stub;

        FixedAssetWorkflowTarget(ChannelRegistry channels) {
            this.stub = FixedAssetWorkflowServiceGrpc.newBlockingStub(channels.lookup("acme.assets.v1.FixedAssetWorkflowService"));
        }

        @Override
        public void forward(Extract snapshot) {
            stub.resumeFixedAssetWorkflow(ResumeFixedAssetWorkflowRequest.newBuilder()
                    .setFixedAssetId(snapshot.correlationId())
                    .build());
        }
    }

    /** Sends snapshots to acme.customers.v1.CustomerSegmentCalculationService. */
    static final class CustomerSegmentCalculationTarget implements Target {
        private final CustomerSegmentCalculationServiceGrpc.CustomerSegmentCalculationServiceBlockingStub stub;

        CustomerSegmentCalculationTarget(ChannelRegistry channels) {
            this.stub = CustomerSegmentCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.customers.v1.CustomerSegmentCalculationService"));
        }

        @Override
        public void forward(Extract snapshot) {
            stub.explainCustomerSegmentCalculation(ExplainCustomerSegmentCalculationRequest.newBuilder()
                    .setCustomerSegment(CustomerSegment.newBuilder().setDescription(snapshot.correlationId()))
                    .setCustomerSegmentId(snapshot.name())
                    .build());
        }
    }

    /** Passes snapshots to acme.seating.v1.SeatMapQueryService. */
    static final class SeatMapQueryTarget implements Target {
        private final SeatMapQueryServiceGrpc.SeatMapQueryServiceBlockingStub stub;

        SeatMapQueryTarget(ChannelRegistry channels) {
            this.stub = SeatMapQueryServiceGrpc.newBlockingStub(channels.lookup("acme.seating.v1.SeatMapQueryService"));
        }

        @Override
        public void forward(Extract snapshot) {
            stub.countSeatMaps(CountSeatMapsRequest.newBuilder()
                    .setFilter(CountSeatMapsRequest.Filter.newBuilder().setQuery(snapshot.correlationId()).setRegion(snapshot.name()))
                    .build());
        }
    }

    /** Writes snapshots to acme.chat.v1.ChatRoomCalculationService. */
    static final class ChatRoomCalculationTarget implements Target {
        private final ChatRoomCalculationServiceGrpc.ChatRoomCalculationServiceBlockingStub stub;

        ChatRoomCalculationTarget(ChannelRegistry channels) {
            this.stub = ChatRoomCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.chat.v1.ChatRoomCalculationService"));
        }

        @Override
        public void forward(Extract snapshot) {
            stub.estimateChatRoom(EstimateChatRoomRequest.newBuilder()
                    .setChatRoomId(snapshot.correlationId())
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var upstream = ControlLifecycleServiceGrpc.newBlockingStub(channels.lookup("acme.compliance.v1.ControlLifecycleService"));
        var got = upstream.getControlLifecycle(GetControlLifecycleRequest.newBuilder().setControlId("live-sync-control-lifecycle-name").build());
        Extract snapshot = new Extract(got.getControl().getName(), got.getResult().getCorrelationId());
        Target[] chain = {
            new FixedAssetWorkflowTarget(channels),
            new CustomerSegmentCalculationTarget(channels),
            new SeatMapQueryTarget(channels),
            new ChatRoomCalculationTarget(channels)
        };
        chain[3].forward(snapshot);
    }
}
