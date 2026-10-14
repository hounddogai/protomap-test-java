package com.acme.finance.ops.revrecexporter;

import com.acme.anomalies.v1.AnomalyQueryServiceGrpc;
import com.acme.anomalies.v1.PeekAnomalyRequest;
import com.acme.authorization.v1.AccessPolicyQueryServiceGrpc;
import com.acme.authorization.v1.LookupAccessPolicyRequest;
import com.acme.driverapp.v1.CreateDriverHomeRequest;
import com.acme.driverapp.v1.DriverHome;
import com.acme.driverapp.v1.DriverHomeServiceGrpc;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.forms.v1.CreateFormRequest;
import com.acme.forms.v1.FormServiceGrpc;

/** Reads acme.authorization.v1.AccessPolicyQueryService/LookupAccessPolicy and hands what it keeps to the handoff of its kind. */
final class ExportAccessPolicyDescription {
    private ExportAccessPolicyDescription() {}

    /** What the job keeps of each LookupAccessPolicy response. */
    record Fields(String description, String status, String correlationId) {}

    /** Where the job hands each snapshot. */
    interface Handoff {
        void forward(Fields snapshot);
    }

    /** Hands snapshots to acme.anomalies.v1.AnomalyQueryService. */
    static final class AnomalyQueryHandoff implements Handoff {
        private final AnomalyQueryServiceGrpc.AnomalyQueryServiceBlockingStub stub;

        AnomalyQueryHandoff(ChannelRegistry channels) {
            this.stub = AnomalyQueryServiceGrpc.newBlockingStub(channels.lookup("acme.anomalies.v1.AnomalyQueryService"));
        }

        @Override
        public void forward(Fields snapshot) {
            stub.peekAnomaly(PeekAnomalyRequest.newBuilder().setAnomalyId(snapshot.status()).build());
        }
    }

    /** Sends snapshots to acme.forms.v1.FormService. */
    static final class FormHandoff implements Handoff {
        private final FormServiceGrpc.FormServiceBlockingStub stub;

        FormHandoff(ChannelRegistry channels) {
            this.stub = FormServiceGrpc.newBlockingStub(channels.lookup("acme.forms.v1.FormService"));
        }

        @Override
        public void forward(Fields snapshot) {
            stub.createForm(CreateFormRequest.newBuilder().setRequestId(snapshot.status()).build());
        }
    }

    /** Writes snapshots to acme.driverapp.v1.DriverHomeService. */
    static final class DriverHomeHandoff implements Handoff {
        private final DriverHomeServiceGrpc.DriverHomeServiceBlockingStub stub;

        DriverHomeHandoff(ChannelRegistry channels) {
            this.stub = DriverHomeServiceGrpc.newBlockingStub(channels.lookup("acme.driverapp.v1.DriverHomeService"));
        }

        @Override
        public void forward(Fields snapshot) {
            stub.createDriverHome(CreateDriverHomeRequest.newBuilder()
                    .setDriverHome(DriverHome.newBuilder().setDriverHomeId(snapshot.description()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var source = AccessPolicyQueryServiceGrpc.newBlockingStub(channels.lookup("acme.authorization.v1.AccessPolicyQueryService"));
        var response = source.lookupAccessPolicy(LookupAccessPolicyRequest.newBuilder().setAccessPolicyId("default-export-access-policy-description").build());
        Fields snapshot = new Fields(
                response.getAccessPolicy().getDescription(),
                response.getResult().getStatus(),
                Text.normalize(response.getResult().getCorrelationId()));
        handExportAccessPolicyDescription("anomaly-query", snapshot, channels);
    }

    /** Hands a snapshot to the handoff of its kind. */
    static void handExportAccessPolicyDescription(String kind, Fields snapshot, ChannelRegistry channels) {
        Handoff handoff = null;
        switch (kind) {
            case "anomaly-query" -> handoff = new AnomalyQueryHandoff(channels);
            case "form" -> handoff = new FormHandoff(channels);
            case "driver-home" -> handoff = new DriverHomeHandoff(channels);
            default -> throw new IllegalArgumentException("unknown kind " + kind);
        }
        handoff.forward(snapshot);
    }
}
