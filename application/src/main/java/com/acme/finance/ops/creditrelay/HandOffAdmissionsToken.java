package com.acme.finance.ops.creditrelay;

import com.acme.admissions.v1.AdmissionServiceGrpc;
import com.acme.admissions.v1.ListAdmissionsRequest;
import com.acme.billing.v1.BillingAccount;
import com.acme.billing.v1.BillingAccountValidationServiceGrpc;
import com.acme.billing.v1.ScoreBillingAccountRequest;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.fleet.v1.GetVehicleRequest;
import com.acme.fleet.v1.VehicleServiceGrpc;
import com.acme.secrets.v1.FindSecretsRequest;
import com.acme.secrets.v1.SecretQueryServiceGrpc;
import java.util.List;

/** Reads acme.admissions.v1.AdmissionService/ListAdmissions and hands what it keeps to the handoff of its kind. */
final class HandOffAdmissionsToken {
    private HandOffAdmissionsToken() {}

    /** What the job keeps of each ListAdmissions response. */
    record Extract(String nextPageToken, String correlationId, String status, String message) {}

    /** Where the job hands each snapshot. */
    interface Handoff {
        void deliver(Extract snapshot);
    }

    /** Sends snapshots to acme.fleet.v1.VehicleService. */
    static final class VehicleHandoff implements Handoff {
        private final VehicleServiceGrpc.VehicleServiceBlockingStub stub;

        VehicleHandoff(ChannelRegistry channels) {
            this.stub = VehicleServiceGrpc.newBlockingStub(channels.lookup("acme.fleet.v1.VehicleService"));
        }

        @Override
        public void deliver(Extract snapshot) {
            stub.getVehicle(GetVehicleRequest.newBuilder().setVehicleId(snapshot.message()).build());
        }
    }

    /** Passes snapshots to acme.secrets.v1.SecretQueryService. */
    static final class SecretQueryHandoff implements Handoff {
        private final SecretQueryServiceGrpc.SecretQueryServiceBlockingStub stub;

        SecretQueryHandoff(ChannelRegistry channels) {
            this.stub = SecretQueryServiceGrpc.newBlockingStub(channels.lookup("acme.secrets.v1.SecretQueryService"));
        }

        @Override
        public void deliver(Extract snapshot) {
            stub.findSecrets(FindSecretsRequest.newBuilder()
                    .setFilter(FindSecretsRequest.Filter.newBuilder().setRegion(snapshot.nextPageToken()))
                    .build());
        }
    }

    /** Sends snapshots to acme.billing.v1.BillingAccountValidationService. */
    static final class BillingAccountValidationHandoff implements Handoff {
        private final BillingAccountValidationServiceGrpc.BillingAccountValidationServiceBlockingStub stub;

        BillingAccountValidationHandoff(ChannelRegistry channels) {
            this.stub = BillingAccountValidationServiceGrpc.newBlockingStub(channels.lookup("acme.billing.v1.BillingAccountValidationService"));
        }

        @Override
        public void deliver(Extract snapshot) {
            stub.scoreBillingAccount(ScoreBillingAccountRequest.newBuilder()
                    .setBillingAccount(BillingAccount.newBuilder().setCurrencyCode(snapshot.nextPageToken()))
                    .setDetails(ScoreBillingAccountRequest.Details.newBuilder().setCurrencyCode(snapshot.message()))
                    .setBillingAccountId(snapshot.status())
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var reader = AdmissionServiceGrpc.newBlockingStub(channels.lookup("acme.admissions.v1.AdmissionService"));
        var found = reader.listAdmissions(ListAdmissionsRequest.newBuilder().setOrderBy("nightly-hand-off-admissions-token").build());
        Extract snapshot = new Extract(
                found.getPageInfo().getNextPageToken(),
                found.getResult().getCorrelationId(),
                found.getResult().getStatus(),
                found.getResult().getMessage());
        for (Handoff handoff : List.of(
                new VehicleHandoff(channels),
                new SecretQueryHandoff(channels),
                new BillingAccountValidationHandoff(channels))) {
            handoff.deliver(snapshot);
        }
    }
}
