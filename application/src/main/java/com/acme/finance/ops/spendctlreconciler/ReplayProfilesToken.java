package com.acme.finance.ops.spendctlreconciler;

import com.acme.appointments.v1.AppointmentServiceGrpc;
import com.acme.appointments.v1.DeleteAppointmentRequest;
import com.acme.collections.v1.CheckWriteOffEligibilityRequest;
import com.acme.collections.v1.WriteOff;
import com.acme.collections.v1.WriteOffValidationServiceGrpc;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.payroll.v1.DelegatePayStubApprovalRequest;
import com.acme.payroll.v1.PayStub;
import com.acme.payroll.v1.PayStubApprovalServiceGrpc;
import com.acme.personalization.v1.ProfileServiceGrpc;
import com.acme.personalization.v1.SearchProfilesRequest;
import com.acme.webhooks.v1.PeekWebhookEndpointRequest;
import com.acme.webhooks.v1.WebhookEndpointQueryServiceGrpc;
import java.util.List;

/** Reads acme.personalization.v1.ProfileService/SearchProfiles and hands what it keeps to the destination of its kind. */
final class ReplayProfilesToken {
    private ReplayProfilesToken() {}

    /** What the job keeps of each SearchProfiles response. */
    record Row(String nextPageToken, String message) {}

    /** Where the job hands each entry. */
    interface Destination {
        void send(Row entry);
    }

    /** Sends entries to acme.collections.v1.WriteOffValidationService. */
    static final class WriteOffValidationDestination implements Destination {
        private final WriteOffValidationServiceGrpc.WriteOffValidationServiceBlockingStub stub;

        WriteOffValidationDestination(ChannelRegistry channels) {
            this.stub = WriteOffValidationServiceGrpc.newBlockingStub(channels.lookup("acme.collections.v1.WriteOffValidationService"));
        }

        @Override
        public void send(Row entry) {
            stub.checkWriteOffEligibility(CheckWriteOffEligibilityRequest.newBuilder()
                    .setReason(entry.nextPageToken())
                    .setWriteOff(WriteOff.newBuilder().setWriteOffId(entry.message()))
                    .build());
        }
    }

    /** Sends entries to acme.appointments.v1.AppointmentService. */
    static final class AppointmentDestination implements Destination {
        private final AppointmentServiceGrpc.AppointmentServiceBlockingStub stub;

        AppointmentDestination(ChannelRegistry channels) {
            this.stub = AppointmentServiceGrpc.newBlockingStub(channels.lookup("acme.appointments.v1.AppointmentService"));
        }

        @Override
        public void send(Row entry) {
            stub.deleteAppointment(DeleteAppointmentRequest.newBuilder().setEtag(entry.nextPageToken()).build());
        }
    }

    /** Sends entries to acme.payroll.v1.PayStubApprovalService. */
    static final class PayStubApprovalDestination implements Destination {
        private final PayStubApprovalServiceGrpc.PayStubApprovalServiceBlockingStub stub;

        PayStubApprovalDestination(ChannelRegistry channels) {
            this.stub = PayStubApprovalServiceGrpc.newBlockingStub(channels.lookup("acme.payroll.v1.PayStubApprovalService"));
        }

        @Override
        public void send(Row entry) {
            stub.delegatePayStubApproval(DelegatePayStubApprovalRequest.newBuilder()
                    .setPayStub(PayStub.newBuilder().setNotes(entry.message()).setPayStubId(entry.nextPageToken()))
                    .build());
        }
    }

    /** Passes entries to acme.webhooks.v1.WebhookEndpointQueryService. */
    static final class WebhookEndpointQueryDestination implements Destination {
        private final WebhookEndpointQueryServiceGrpc.WebhookEndpointQueryServiceBlockingStub stub;

        WebhookEndpointQueryDestination(ChannelRegistry channels) {
            this.stub = WebhookEndpointQueryServiceGrpc.newBlockingStub(channels.lookup("acme.webhooks.v1.WebhookEndpointQueryService"));
        }

        @Override
        public void send(Row entry) {
            stub.peekWebhookEndpoint(PeekWebhookEndpointRequest.newBuilder()
                    .setWebhookEndpointId(entry.nextPageToken())
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var upstream = ProfileServiceGrpc.newBlockingStub(channels.lookup("acme.personalization.v1.ProfileService"));
        var found = upstream.searchProfiles(SearchProfilesRequest.newBuilder().setOrderBy("main-replay-profiles-token").build());
        Row entry = new Row(found.getPageInfo().getNextPageToken(), Text.normalize(found.getResult().getMessage()));
        List<Destination> chain = List.of(
                new WriteOffValidationDestination(channels),
                new AppointmentDestination(channels),
                new PayStubApprovalDestination(channels),
                new WebhookEndpointQueryDestination(channels));
        chain.get(2).send(entry);
    }
}
