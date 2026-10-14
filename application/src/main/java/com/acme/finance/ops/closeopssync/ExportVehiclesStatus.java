package com.acme.finance.ops.closeopssync;

import com.acme.documents.v1.DocumentValidationServiceGrpc;
import com.acme.documents.v1.GetDocumentRulesRequest;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.fleet.v1.CountVehiclesRequest;
import com.acme.fleet.v1.VehicleQueryServiceGrpc;
import com.acme.insurance.v1.CoverageLifecycleServiceGrpc;
import com.acme.insurance.v1.SuspendCoverageRequest;
import java.util.Map;
import java.util.function.Supplier;

/** Reads acme.fleet.v1.VehicleQueryService/CountVehicles and hands what it keeps to the handoff of its kind. */
final class ExportVehiclesStatus {
    private ExportVehiclesStatus() {}

    /** What the job keeps of each CountVehicles response. */
    record Snapshot(String status, String message) {}

    /** Where the job hands each entry. */
    interface Handoff {
        void push(Snapshot entry);
    }

    /** Sends entries to acme.documents.v1.DocumentValidationService. */
    static final class DocumentValidationHandoff implements Handoff {
        private final DocumentValidationServiceGrpc.DocumentValidationServiceBlockingStub stub;

        DocumentValidationHandoff(ChannelRegistry channels) {
            this.stub = DocumentValidationServiceGrpc.newBlockingStub(channels.lookup("acme.documents.v1.DocumentValidationService"));
        }

        @Override
        public void push(Snapshot entry) {
            stub.getDocumentRules(GetDocumentRulesRequest.newBuilder().setDocumentId(entry.status()).build());
        }
    }

    /** Hands entries to acme.insurance.v1.CoverageLifecycleService. */
    static final class CoverageLifecycleHandoff implements Handoff {
        private final CoverageLifecycleServiceGrpc.CoverageLifecycleServiceBlockingStub stub;

        CoverageLifecycleHandoff(ChannelRegistry channels) {
            this.stub = CoverageLifecycleServiceGrpc.newBlockingStub(channels.lookup("acme.insurance.v1.CoverageLifecycleService"));
        }

        @Override
        public void push(Snapshot entry) {
            stub.suspendCoverage(SuspendCoverageRequest.newBuilder()
                    .setDetails(SuspendCoverageRequest.Details.newBuilder().setReasonCode(entry.message()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var upstream = VehicleQueryServiceGrpc.newBlockingStub(channels.lookup("acme.fleet.v1.VehicleQueryService"));
        var response = upstream.countVehicles(CountVehiclesRequest.newBuilder().setOrderBy("current-export-vehicles-status").build());
        Snapshot entry = new Snapshot(
                Text.normalize(response.getResult().getStatus()),
                response.getResult().getMessage());
        Map<String, Supplier<Handoff>> factories = Map.of(
                "document-validation", () -> new DocumentValidationHandoff(channels),
                "coverage-lifecycle", () -> new CoverageLifecycleHandoff(channels));
        factories.get("document-validation").get().push(entry);
    }
}
