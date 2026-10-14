package com.acme.finance.ops.spendctlbackfill;

import com.acme.billing.v1.PaymentTerm;
import com.acme.billing.v1.PaymentTermApprovalServiceGrpc;
import com.acme.billing.v1.SubmitPaymentTermRequest;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.identity.v1.CheckUserEligibilityRequest;
import com.acme.identity.v1.User;
import com.acme.identity.v1.UserValidationServiceGrpc;
import com.acme.insurance.v1.ActivateClaimRequest;
import com.acme.insurance.v1.ClaimLifecycleServiceGrpc;
import com.acme.labeling.v1.DeleteLabelingTaskRequest;
import com.acme.labeling.v1.LabelingTaskServiceGrpc;

/** Reads acme.labeling.v1.LabelingTaskService/DeleteLabelingTask and hands what it keeps to the destination of its kind. */
final class CopyLabelingTaskMessage {
    private CopyLabelingTaskMessage() {}

    /** What the job keeps of each DeleteLabelingTask response. */
    record Entry(String message, String status, String correlationId) {}

    /** Where the job hands each snapshot. */
    interface Destination {
        void push(Entry snapshot);
    }

    /** Passes snapshots to acme.insurance.v1.ClaimLifecycleService. */
    static final class ClaimLifecycleDestination implements Destination {
        private final ClaimLifecycleServiceGrpc.ClaimLifecycleServiceBlockingStub stub;

        ClaimLifecycleDestination(ChannelRegistry channels) {
            this.stub = ClaimLifecycleServiceGrpc.newBlockingStub(channels.lookup("acme.insurance.v1.ClaimLifecycleService"));
        }

        @Override
        public void push(Entry snapshot) {
            stub.activateClaim(ActivateClaimRequest.newBuilder()
                    .setClaimId(snapshot.correlationId())
                    .setReason(snapshot.message())
                    .build());
        }
    }

    /** Writes snapshots to acme.billing.v1.PaymentTermApprovalService. */
    static final class PaymentTermApprovalDestination implements Destination {
        private final PaymentTermApprovalServiceGrpc.PaymentTermApprovalServiceBlockingStub stub;

        PaymentTermApprovalDestination(ChannelRegistry channels) {
            this.stub = PaymentTermApprovalServiceGrpc.newBlockingStub(channels.lookup("acme.billing.v1.PaymentTermApprovalService"));
        }

        @Override
        public void push(Entry snapshot) {
            stub.submitPaymentTerm(SubmitPaymentTermRequest.newBuilder()
                    .setPaymentTerm(PaymentTerm.newBuilder().setDescription(snapshot.status()))
                    .build());
        }
    }

    /** Sends snapshots to acme.identity.v1.UserValidationService. */
    static final class UserValidationDestination implements Destination {
        private final UserValidationServiceGrpc.UserValidationServiceBlockingStub stub;

        UserValidationDestination(ChannelRegistry channels) {
            this.stub = UserValidationServiceGrpc.newBlockingStub(channels.lookup("acme.identity.v1.UserValidationService"));
        }

        @Override
        public void push(Entry snapshot) {
            stub.checkUserEligibility(CheckUserEligibilityRequest.newBuilder()
                    .setUser(User.newBuilder().setUserId(snapshot.message()))
                    .setDetails(CheckUserEligibilityRequest.Details.newBuilder().setLocale(snapshot.correlationId()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var origin = LabelingTaskServiceGrpc.newBlockingStub(channels.lookup("acme.labeling.v1.LabelingTaskService"));
        var got = origin.deleteLabelingTask(DeleteLabelingTaskRequest.newBuilder().setLabelingTaskId("live-copy-labeling-task-message").build());
        Entry snapshot = new Entry(
                got.getResult().getMessage(),
                Text.normalize(got.getResult().getStatus()),
                Text.normalize(got.getResult().getCorrelationId()));
        deliverCopyLabelingTaskMessage("claim-lifecycle", snapshot, channels);
    }

    /** Hands a snapshot to the destination of its kind. */
    static void deliverCopyLabelingTaskMessage(String kind, Entry snapshot, ChannelRegistry channels) {
        Destination destination = null;
        switch (kind) {
            case "claim-lifecycle" -> destination = new ClaimLifecycleDestination(channels);
            case "payment-term-approval" -> destination = new PaymentTermApprovalDestination(channels);
            case "user-validation" -> destination = new UserValidationDestination(channels);
            default -> throw new IllegalArgumentException("unknown kind " + kind);
        }
        destination.push(snapshot);
    }
}
