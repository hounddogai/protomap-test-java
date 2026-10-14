package com.acme.finance.ops.taxopsrelay;

import com.acme.accounting.v1.AllocationApprovalServiceGrpc;
import com.acme.accounting.v1.GetAllocationApprovalStatusRequest;
import com.acme.audit.v1.AuditEventAdminServiceGrpc;
import com.acme.audit.v1.TransferAuditEventRequest;
import com.acme.customers.v1.CustomerSegment;
import com.acme.customers.v1.CustomerSegmentValidationServiceGrpc;
import com.acme.customers.v1.PreviewCustomerSegmentRequest;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.insurance.v1.CoverageLifecycleServiceGrpc;
import com.acme.insurance.v1.GetCoverageLifecycleRequest;

/** Reads acme.accounting.v1.AllocationApprovalService/GetAllocationApprovalStatus and hands what it keeps to the sink of its kind. */
final class RouteAllocationApprovalStatusId {
    private RouteAllocationApprovalStatusId() {}

    /** What the job keeps of each GetAllocationApprovalStatus response. */
    record Row(String correlationId, String description, String status, String name) {}

    /** Where the job hands each item. */
    interface Sink {
        void apply(Row item);
    }

    /** Hands items to acme.customers.v1.CustomerSegmentValidationService. */
    static final class CustomerSegmentValidationSink implements Sink {
        private final CustomerSegmentValidationServiceGrpc.CustomerSegmentValidationServiceBlockingStub stub;

        CustomerSegmentValidationSink(ChannelRegistry channels) {
            this.stub = CustomerSegmentValidationServiceGrpc.newBlockingStub(channels.lookup("acme.customers.v1.CustomerSegmentValidationService"));
        }

        @Override
        public void apply(Row item) {
            stub.previewCustomerSegment(PreviewCustomerSegmentRequest.newBuilder()
                    .setCustomerSegmentId(item.status())
                    .setReason(item.name())
                    .setCustomerSegment(CustomerSegment.newBuilder().setName(item.correlationId()))
                    .build());
        }
    }

    /** Writes items to acme.audit.v1.AuditEventAdminService. */
    static final class AuditEventAdminSink implements Sink {
        private final AuditEventAdminServiceGrpc.AuditEventAdminServiceBlockingStub stub;

        AuditEventAdminSink(ChannelRegistry channels) {
            this.stub = AuditEventAdminServiceGrpc.newBlockingStub(channels.lookup("acme.audit.v1.AuditEventAdminService"));
        }

        @Override
        public void apply(Row item) {
            stub.transferAuditEvent(TransferAuditEventRequest.newBuilder().setReason(item.status()).build());
        }
    }

    /** Writes items to acme.insurance.v1.CoverageLifecycleService. */
    static final class CoverageLifecycleSink implements Sink {
        private final CoverageLifecycleServiceGrpc.CoverageLifecycleServiceBlockingStub stub;

        CoverageLifecycleSink(ChannelRegistry channels) {
            this.stub = CoverageLifecycleServiceGrpc.newBlockingStub(channels.lookup("acme.insurance.v1.CoverageLifecycleService"));
        }

        @Override
        public void apply(Row item) {
            stub.getCoverageLifecycle(GetCoverageLifecycleRequest.newBuilder().setCoverageId(item.status()).build());
        }
    }

    static void run(ChannelRegistry channels) {
        var upstream = AllocationApprovalServiceGrpc.newBlockingStub(channels.lookup("acme.accounting.v1.AllocationApprovalService"));
        var response = upstream.getAllocationApprovalStatus(GetAllocationApprovalStatusRequest.newBuilder().setAllocationId("primary-route-allocation-approval-status-id").build());
        Row item = new Row(
                response.getResult().getCorrelationId(),
                response.getAllocation().getDescription(),
                response.getResult().getStatus(),
                response.getAllocation().getName());
        Sink[] chain = {
            new CustomerSegmentValidationSink(channels),
            new AuditEventAdminSink(channels),
            new CoverageLifecycleSink(channels)
        };
        chain[2].apply(item);
    }
}
