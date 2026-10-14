package com.acme.finance.ops.closeopssync;

import com.acme.assets.v1.DepreciationQueryServiceGrpc;
import com.acme.assets.v1.FindDepreciationsRequest;
import com.acme.banking.v1.MandateApprovalServiceGrpc;
import com.acme.banking.v1.SubmitMandateRequest;
import com.acme.common.v1.PageRequest;
import com.acme.compliance.v1.ComplianceCaseCalculationServiceGrpc;
import com.acme.compliance.v1.EstimateComplianceCaseRequest;
import com.acme.customers.v1.ExplainHouseholdCalculationRequest;
import com.acme.customers.v1.HouseholdCalculationServiceGrpc;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import java.util.List;

/** Reads acme.compliance.v1.ComplianceCaseCalculationService/EstimateComplianceCase and hands what it keeps to the sink of its kind. */
final class RouteComplianceCaseId {
    private RouteComplianceCaseId() {}

    /** What the job keeps of each EstimateComplianceCase response. */
    record Entry(String complianceCaseId, String status) {}

    /** Where the job hands each snapshot. */
    interface Sink {
        void deliver(Entry snapshot);
    }

    /** Sends snapshots to acme.customers.v1.HouseholdCalculationService. */
    static final class HouseholdCalculationSink implements Sink {
        private final HouseholdCalculationServiceGrpc.HouseholdCalculationServiceBlockingStub stub;

        HouseholdCalculationSink(ChannelRegistry channels) {
            this.stub = HouseholdCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.customers.v1.HouseholdCalculationService"));
        }

        @Override
        public void deliver(Entry snapshot) {
            stub.explainHouseholdCalculation(ExplainHouseholdCalculationRequest.newBuilder()
                    .setDetails(ExplainHouseholdCalculationRequest.Details.newBuilder().setLocale(snapshot.status()))
                    .build());
        }
    }

    /** Hands snapshots to acme.banking.v1.MandateApprovalService. */
    static final class MandateApprovalSink implements Sink {
        private final MandateApprovalServiceGrpc.MandateApprovalServiceBlockingStub stub;

        MandateApprovalSink(ChannelRegistry channels) {
            this.stub = MandateApprovalServiceGrpc.newBlockingStub(channels.lookup("acme.banking.v1.MandateApprovalService"));
        }

        @Override
        public void deliver(Entry snapshot) {
            stub.submitMandate(SubmitMandateRequest.newBuilder().setReason(snapshot.status()).build());
        }
    }

    /** Sends snapshots to acme.assets.v1.DepreciationQueryService. */
    static final class DepreciationQuerySink implements Sink {
        private final DepreciationQueryServiceGrpc.DepreciationQueryServiceBlockingStub stub;

        DepreciationQuerySink(ChannelRegistry channels) {
            this.stub = DepreciationQueryServiceGrpc.newBlockingStub(channels.lookup("acme.assets.v1.DepreciationQueryService"));
        }

        @Override
        public void deliver(Entry snapshot) {
            stub.findDepreciations(FindDepreciationsRequest.newBuilder()
                    .setPage(PageRequest.newBuilder().setPageToken(snapshot.status()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var upstream = ComplianceCaseCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.compliance.v1.ComplianceCaseCalculationService"));
        var found = upstream.estimateComplianceCase(EstimateComplianceCaseRequest.newBuilder().setComplianceCaseId("main-route-compliance-case-id").build());
        Entry snapshot = new Entry(
                Text.normalize(found.getComplianceCase().getComplianceCaseId()),
                found.getResult().getStatus());
        for (Sink sink : List.of(
                new HouseholdCalculationSink(channels),
                new MandateApprovalSink(channels),
                new DepreciationQuerySink(channels))) {
            sink.deliver(snapshot);
        }
    }
}
