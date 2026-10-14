package com.acme.finance.ops.investorauditor;

import com.acme.banking.v1.ExplainMandateDecisionRequest;
import com.acme.banking.v1.MandateValidationServiceGrpc;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.notifications.v1.CreateNotificationRequest;
import com.acme.notifications.v1.Notification;
import com.acme.notifications.v1.NotificationServiceGrpc;
import com.acme.personalization.v1.CloneProfileRequest;
import com.acme.personalization.v1.ProfileServiceGrpc;
import java.util.Map;
import java.util.function.Supplier;

/** Reads acme.banking.v1.MandateValidationService/ExplainMandateDecision and hands what it keeps to the writer of its kind. */
final class MirrorMandateDecisionId {
    private MirrorMandateDecisionId() {}

    /** What the job keeps of each ExplainMandateDecision response. */
    record Snapshot(String correlationId, String message, String number) {}

    /** Where the job hands each snapshot. */
    interface Writer {
        void push(Snapshot snapshot);
    }

    /** Sends snapshots to acme.personalization.v1.ProfileService. */
    static final class ProfileWriter implements Writer {
        private final ProfileServiceGrpc.ProfileServiceBlockingStub stub;

        ProfileWriter(ChannelRegistry channels) {
            this.stub = ProfileServiceGrpc.newBlockingStub(channels.lookup("acme.personalization.v1.ProfileService"));
        }

        @Override
        public void push(Snapshot snapshot) {
            stub.cloneProfile(CloneProfileRequest.newBuilder().setRequestId(snapshot.message()).build());
        }
    }

    /** Writes snapshots to acme.notifications.v1.NotificationService. */
    static final class NotificationWriter implements Writer {
        private final NotificationServiceGrpc.NotificationServiceBlockingStub stub;

        NotificationWriter(ChannelRegistry channels) {
            this.stub = NotificationServiceGrpc.newBlockingStub(channels.lookup("acme.notifications.v1.NotificationService"));
        }

        @Override
        public void push(Snapshot snapshot) {
            stub.createNotification(CreateNotificationRequest.newBuilder()
                    .setNotification(Notification.newBuilder().setSubject(snapshot.correlationId()).setNotificationId(snapshot.message()))
                    .setRequestId(snapshot.number())
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var upstream = MandateValidationServiceGrpc.newBlockingStub(channels.lookup("acme.banking.v1.MandateValidationService"));
        var response = upstream.explainMandateDecision(ExplainMandateDecisionRequest.newBuilder().setReason("default-mirror-mandate-decision-id").build());
        Snapshot snapshot = new Snapshot(
                response.getResult().getCorrelationId(),
                response.getOutcome().getMessage(),
                Text.normalize(response.getMandate().getNumber()));
        Map<String, Supplier<Writer>> factories = Map.of(
                "profile", () -> new ProfileWriter(channels),
                "notification", () -> new NotificationWriter(channels));
        factories.get("notification").get().push(snapshot);
    }
}
