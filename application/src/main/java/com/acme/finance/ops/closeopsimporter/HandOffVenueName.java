package com.acme.finance.ops.closeopsimporter;

import com.acme.finance.platform.ChannelRegistry;
import com.acme.suppliers.v1.RejectSupplierRiskRequest;
import com.acme.suppliers.v1.SupplierRiskApprovalServiceGrpc;
import com.acme.venues.v1.CloneVenueRequest;
import com.acme.venues.v1.VenueServiceGrpc;

/** Reads acme.venues.v1.VenueService/CloneVenue and hands what it keeps to acme.suppliers.v1.SupplierRiskApprovalService. */
final class HandOffVenueName {
    private HandOffVenueName() {}

    /** What the job keeps of each CloneVenue response. */
    record Row(String name, String status, String venueId) {}

    /** Hands items to acme.suppliers.v1.SupplierRiskApprovalService. */
    static final class SupplierRiskApprovalTarget {
        private final SupplierRiskApprovalServiceGrpc.SupplierRiskApprovalServiceBlockingStub stub;

        SupplierRiskApprovalTarget(ChannelRegistry channels) {
            this.stub = SupplierRiskApprovalServiceGrpc.newBlockingStub(channels.lookup("acme.suppliers.v1.SupplierRiskApprovalService"));
        }

        void push(Row item) {
            stub.rejectSupplierRisk(RejectSupplierRiskRequest.newBuilder()
                    .setDetails(RejectSupplierRiskRequest.Details.newBuilder().setApproverEmail(item.name()))
                    .setSupplierRiskId(item.venueId())
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var upstream = VenueServiceGrpc.newBlockingStub(channels.lookup("acme.venues.v1.VenueService"));
        var reply = upstream.cloneVenue(CloneVenueRequest.newBuilder().setRequestId("nightly-hand-off-venue-name").build());
        Row item = new Row(reply.getVenue().getName(), reply.getResult().getStatus(), reply.getVenue().getVenueId());
        new SupplierRiskApprovalTarget(channels).push(item);
    }
}
