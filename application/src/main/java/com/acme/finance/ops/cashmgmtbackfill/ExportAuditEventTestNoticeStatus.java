package com.acme.finance.ops.cashmgmtbackfill;

import com.acme.accounting.v1.AllocationValidationServiceGrpc;
import com.acme.accounting.v1.ScoreAllocationRequest;
import com.acme.audit.v1.AuditEventNotificationServiceGrpc;
import com.acme.audit.v1.SendAuditEventTestNoticeRequest;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.lending.v1.DelegateLoanApplicationApprovalRequest;
import com.acme.lending.v1.LoanApplication;
import com.acme.lending.v1.LoanApplicationApprovalServiceGrpc;
import com.acme.personalization.v1.Profile;
import com.acme.personalization.v1.ProfileServiceGrpc;
import com.acme.personalization.v1.UpdateProfileRequest;
import com.acme.routing.v1.DeleteRouteRequest;
import com.acme.routing.v1.RouteServiceGrpc;

/** Reads acme.audit.v1.AuditEventNotificationService/SendAuditEventTestNotice and hands what it keeps to the sink of its kind. */
final class ExportAuditEventTestNoticeStatus {
    private ExportAuditEventTestNoticeStatus() {}

    /** What the job keeps of each SendAuditEventTestNotice response. */
    record Row(String status, String auditEventId, String message, String resultStatus) {}

    /** Where the job hands each entry. */
    interface Sink {
        void deliver(Row entry);
    }

    /** Hands entries to acme.accounting.v1.AllocationValidationService. */
    static final class AllocationValidationSink implements Sink {
        private final AllocationValidationServiceGrpc.AllocationValidationServiceBlockingStub stub;

        AllocationValidationSink(ChannelRegistry channels) {
            this.stub = AllocationValidationServiceGrpc.newBlockingStub(channels.lookup("acme.accounting.v1.AllocationValidationService"));
        }

        @Override
        public void deliver(Row entry) {
            stub.scoreAllocation(ScoreAllocationRequest.newBuilder().setReason(entry.resultStatus()).build());
        }
    }

    /** Hands entries to acme.routing.v1.RouteService. */
    static final class RouteSink implements Sink {
        private final RouteServiceGrpc.RouteServiceBlockingStub stub;

        RouteSink(ChannelRegistry channels) {
            this.stub = RouteServiceGrpc.newBlockingStub(channels.lookup("acme.routing.v1.RouteService"));
        }

        @Override
        public void deliver(Row entry) {
            stub.deleteRoute(DeleteRouteRequest.newBuilder()
                    .setRouteId(entry.message())
                    .setEtag(entry.resultStatus())
                    .build());
        }
    }

    /** Sends entries to acme.personalization.v1.ProfileService. */
    static final class ProfileSink implements Sink {
        private final ProfileServiceGrpc.ProfileServiceBlockingStub stub;

        ProfileSink(ChannelRegistry channels) {
            this.stub = ProfileServiceGrpc.newBlockingStub(channels.lookup("acme.personalization.v1.ProfileService"));
        }

        @Override
        public void deliver(Row entry) {
            stub.updateProfile(UpdateProfileRequest.newBuilder()
                    .setProfile(Profile.newBuilder().setProfileId(entry.resultStatus()))
                    .build());
        }
    }

    /** Sends entries to acme.lending.v1.LoanApplicationApprovalService. */
    static final class LoanApplicationApprovalSink implements Sink {
        private final LoanApplicationApprovalServiceGrpc.LoanApplicationApprovalServiceBlockingStub stub;

        LoanApplicationApprovalSink(ChannelRegistry channels) {
            this.stub = LoanApplicationApprovalServiceGrpc.newBlockingStub(channels.lookup("acme.lending.v1.LoanApplicationApprovalService"));
        }

        @Override
        public void deliver(Row entry) {
            stub.delegateLoanApplicationApproval(DelegateLoanApplicationApprovalRequest.newBuilder()
                    .setDetails(DelegateLoanApplicationApprovalRequest.Details.newBuilder().setApproverEmail(entry.resultStatus()))
                    .setReason(entry.auditEventId())
                    .setLoanApplication(LoanApplication.newBuilder().setNumber(entry.status()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var upstream = AuditEventNotificationServiceGrpc.newBlockingStub(channels.lookup("acme.audit.v1.AuditEventNotificationService"));
        var found = upstream.sendAuditEventTestNotice(SendAuditEventTestNoticeRequest.newBuilder().setAuditEventId("primary-export-audit-event-test-notice-status").build());
        Row entry = new Row(
                found.getOutcome().getStatus(),
                found.getAuditEvent().getAuditEventId(),
                found.getResult().getMessage(),
                found.getResult().getStatus());
        deliverExportAuditEventTestNoticeStatus("profile", entry, channels);
    }

    /** Hands an entry to the sink of its kind. */
    static void deliverExportAuditEventTestNoticeStatus(String kind, Row entry, ChannelRegistry channels) {
        Sink sink = switch (kind) {
            case "allocation-validation" -> new AllocationValidationSink(channels);
            case "route" -> new RouteSink(channels);
            case "profile" -> new ProfileSink(channels);
            case "loan-application-approval" -> new LoanApplicationApprovalSink(channels);
            default -> throw new IllegalArgumentException("unknown kind " + kind);
        };
        sink.deliver(entry);
    }
}
