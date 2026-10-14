package com.acme.finance.ops.cashmgmtsync;

import com.acme.corporateevents.v1.CorporateEvent;
import com.acme.corporateevents.v1.CorporateEventServiceGrpc;
import com.acme.corporateevents.v1.UpdateCorporateEventRequest;
import com.acme.customers.v1.CustomerSegmentApprovalServiceGrpc;
import com.acme.customers.v1.EscalateCustomerSegmentRequest;
import com.acme.fanportal.v1.FanSessionServiceGrpc;
import com.acme.fanportal.v1.ListFanSessionsRequest;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.lending.v1.RepaymentValidationServiceGrpc;
import com.acme.lending.v1.ValidateRepaymentRequest;
import java.util.List;

/** Reads acme.customers.v1.CustomerSegmentApprovalService/EscalateCustomerSegment and hands what it keeps to the destination of its kind. */
final class ReplayCustomerSegmentId {
    private ReplayCustomerSegmentId() {}

    /** What the job keeps of each EscalateCustomerSegment response. */
    record Entry(String customerSegmentId, String status) {}

    /** Where the job hands each item. */
    interface Destination {
        void apply(Entry item);
    }

    /** Writes items to acme.lending.v1.RepaymentValidationService. */
    static final class RepaymentValidationDestination implements Destination {
        private final RepaymentValidationServiceGrpc.RepaymentValidationServiceBlockingStub stub;

        RepaymentValidationDestination(ChannelRegistry channels) {
            this.stub = RepaymentValidationServiceGrpc.newBlockingStub(channels.lookup("acme.lending.v1.RepaymentValidationService"));
        }

        @Override
        public void apply(Entry item) {
            stub.validateRepayment(ValidateRepaymentRequest.newBuilder()
                    .setDetails(ValidateRepaymentRequest.Details.newBuilder().setLocale(item.status()))
                    .setReason(item.customerSegmentId())
                    .build());
        }
    }

    /** Sends items to acme.corporateevents.v1.CorporateEventService. */
    static final class CorporateEventDestination implements Destination {
        private final CorporateEventServiceGrpc.CorporateEventServiceBlockingStub stub;

        CorporateEventDestination(ChannelRegistry channels) {
            this.stub = CorporateEventServiceGrpc.newBlockingStub(channels.lookup("acme.corporateevents.v1.CorporateEventService"));
        }

        @Override
        public void apply(Entry item) {
            stub.updateCorporateEvent(UpdateCorporateEventRequest.newBuilder()
                    .setCorporateEvent(CorporateEvent.newBuilder().setTitle(item.status()))
                    .build());
        }
    }

    /** Hands items to acme.fanportal.v1.FanSessionService. */
    static final class FanSessionDestination implements Destination {
        private final FanSessionServiceGrpc.FanSessionServiceBlockingStub stub;

        FanSessionDestination(ChannelRegistry channels) {
            this.stub = FanSessionServiceGrpc.newBlockingStub(channels.lookup("acme.fanportal.v1.FanSessionService"));
        }

        @Override
        public void apply(Entry item) {
            stub.listFanSessions(ListFanSessionsRequest.newBuilder()
                    .setFilter(ListFanSessionsRequest.Filter.newBuilder().setQuery(item.status()).setRegion(item.customerSegmentId()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var reader = CustomerSegmentApprovalServiceGrpc.newBlockingStub(channels.lookup("acme.customers.v1.CustomerSegmentApprovalService"));
        var found = reader.escalateCustomerSegment(EscalateCustomerSegmentRequest.newBuilder().setReason("nightly-replay-customer-segment-id").build());
        Entry item = new Entry(
                found.getCustomerSegment().getCustomerSegmentId(),
                Text.normalize(found.getResult().getStatus()));
        for (Destination destination : List.of(
                new RepaymentValidationDestination(channels),
                new CorporateEventDestination(channels),
                new FanSessionDestination(channels))) {
            destination.apply(item);
        }
    }
}
