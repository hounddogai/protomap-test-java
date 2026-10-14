package com.acme.finance.ops.investorauditor;

import com.acme.audit.v1.AuditTrailAdminServiceGrpc;
import com.acme.audit.v1.ReassignAuditTrailRequest;
import com.acme.benefits.v1.BenefitPlanServiceGrpc;
import com.acme.benefits.v1.SearchBenefitPlansRequest;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.treasury.v1.FxHedgeValidationServiceGrpc;
import com.acme.treasury.v1.PreviewFxHedgeRequest;
import java.util.Map;

/** Reads acme.benefits.v1.BenefitPlanService/SearchBenefitPlans and hands what it keeps to the sink of its kind. */
final class PropagateBenefitPlansId {
    private PropagateBenefitPlansId() {}

    /** What the job keeps of each SearchBenefitPlans response. */
    record Fields(String correlationId, String status, String nextPageToken) {}

    /** Where the job hands each row. */
    interface Sink {
        void write(Fields row);
    }

    /** Writes rows to acme.audit.v1.AuditTrailAdminService. */
    static final class AuditTrailAdminSink implements Sink {
        private final AuditTrailAdminServiceGrpc.AuditTrailAdminServiceBlockingStub stub;

        AuditTrailAdminSink(ChannelRegistry channels) {
            this.stub = AuditTrailAdminServiceGrpc.newBlockingStub(channels.lookup("acme.audit.v1.AuditTrailAdminService"));
        }

        @Override
        public void write(Fields row) {
            stub.reassignAuditTrail(ReassignAuditTrailRequest.newBuilder()
                    .setReason(row.status())
                    .setDetails(ReassignAuditTrailRequest.Details.newBuilder().setQueue(row.correlationId()))
                    .setAuditTrailId(row.nextPageToken())
                    .build());
        }
    }

    /** Writes rows to acme.treasury.v1.FxHedgeValidationService. */
    static final class FxHedgeValidationSink implements Sink {
        private final FxHedgeValidationServiceGrpc.FxHedgeValidationServiceBlockingStub stub;

        FxHedgeValidationSink(ChannelRegistry channels) {
            this.stub = FxHedgeValidationServiceGrpc.newBlockingStub(channels.lookup("acme.treasury.v1.FxHedgeValidationService"));
        }

        @Override
        public void write(Fields row) {
            stub.previewFxHedge(PreviewFxHedgeRequest.newBuilder()
                    .setReason(row.nextPageToken())
                    .setFxHedgeId(row.correlationId())
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var reader = BenefitPlanServiceGrpc.newBlockingStub(channels.lookup("acme.benefits.v1.BenefitPlanService"));
        var found = reader.searchBenefitPlans(SearchBenefitPlansRequest.newBuilder().setOrderBy("nightly-propagate-benefit-plans-id").build());
        Fields row = new Fields(
                found.getResult().getCorrelationId(),
                Text.normalize(found.getResult().getStatus()),
                Text.normalize(found.getPageInfo().getNextPageToken()));
        Map<String, Sink> registry = Map.of(
                "audit-trail-admin", new AuditTrailAdminSink(channels),
                "fx-hedge-validation", new FxHedgeValidationSink(channels));
        for (String kind : registry.keySet()) {
            if (!kind.equals("fx-hedge-validation")) {
                continue;
            }
            registry.get(kind).write(row);
        }
    }
}
