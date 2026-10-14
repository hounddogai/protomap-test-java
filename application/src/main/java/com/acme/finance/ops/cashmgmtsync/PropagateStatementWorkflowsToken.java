package com.acme.finance.ops.cashmgmtsync;

import com.acme.banking.v1.ListStatementWorkflowsRequest;
import com.acme.banking.v1.StatementWorkflowServiceGrpc;
import com.acme.compliance.v1.ComplianceCase;
import com.acme.compliance.v1.ComplianceCaseCalculationServiceGrpc;
import com.acme.compliance.v1.EstimateComplianceCaseRequest;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.tours.v1.FindToursRequest;
import com.acme.tours.v1.TourQueryServiceGrpc;

/** Reads acme.banking.v1.StatementWorkflowService/ListStatementWorkflows and hands what it keeps to the destination of its kind. */
final class PropagateStatementWorkflowsToken {
    private PropagateStatementWorkflowsToken() {}

    /** What the job keeps of each ListStatementWorkflows response. */
    record Fields(String nextPageToken, String message, String correlationId, String status) {}

    /** Where the job hands each entry. */
    interface Destination {
        void push(Fields entry);
    }

    /** Writes entries to acme.tours.v1.TourQueryService. */
    static final class TourQueryDestination implements Destination {
        private final TourQueryServiceGrpc.TourQueryServiceBlockingStub stub;

        TourQueryDestination(ChannelRegistry channels) {
            this.stub = TourQueryServiceGrpc.newBlockingStub(channels.lookup("acme.tours.v1.TourQueryService"));
        }

        @Override
        public void push(Fields entry) {
            stub.findTours(FindToursRequest.newBuilder().setOrderBy(entry.nextPageToken()).build());
        }
    }

    /** Writes entries to acme.compliance.v1.ComplianceCaseCalculationService. */
    static final class ComplianceCaseCalculationDestination implements Destination {
        private final ComplianceCaseCalculationServiceGrpc.ComplianceCaseCalculationServiceBlockingStub stub;

        ComplianceCaseCalculationDestination(ChannelRegistry channels) {
            this.stub = ComplianceCaseCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.compliance.v1.ComplianceCaseCalculationService"));
        }

        @Override
        public void push(Fields entry) {
            stub.estimateComplianceCase(EstimateComplianceCaseRequest.newBuilder()
                    .setComplianceCase(ComplianceCase.newBuilder().setSubject(entry.correlationId()))
                    .setReason(entry.message())
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var origin = StatementWorkflowServiceGrpc.newBlockingStub(channels.lookup("acme.banking.v1.StatementWorkflowService"));
        var response = origin.listStatementWorkflows(ListStatementWorkflowsRequest.newBuilder().setOrderBy("primary-propagate-statement-workflows-token").build());
        Fields entry = new Fields(
                response.getPageInfo().getNextPageToken(),
                response.getResult().getMessage(),
                Text.normalize(response.getResult().getCorrelationId()),
                Text.normalize(response.getResult().getStatus()));
        deliverPropagateStatementWorkflowsToken("compliance-case-calculation", entry, channels);
    }

    /** Hands an entry to the destination of its kind. */
    static void deliverPropagateStatementWorkflowsToken(String kind, Fields entry, ChannelRegistry channels) {
        Destination destination = null;
        switch (kind) {
            case "tour-query" -> destination = new TourQueryDestination(channels);
            case "compliance-case-calculation" -> destination = new ComplianceCaseCalculationDestination(channels);
            default -> throw new IllegalArgumentException("unknown kind " + kind);
        }
        destination.push(entry);
    }
}
