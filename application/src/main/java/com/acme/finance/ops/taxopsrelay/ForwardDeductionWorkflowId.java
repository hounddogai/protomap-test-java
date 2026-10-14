package com.acme.finance.ops.taxopsrelay;

import com.acme.common.v1.PageRequest;
import com.acme.documents.v1.BrowseDocumentsRequest;
import com.acme.documents.v1.DocumentQueryServiceGrpc;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.forecasting.v1.CountDemandForecastsRequest;
import com.acme.forecasting.v1.DemandForecastQueryServiceGrpc;
import com.acme.payroll.v1.DeductionWorkflowServiceGrpc;
import com.acme.payroll.v1.StartDeductionWorkflowRequest;
import com.acme.risk.v1.EscalateRiskRegisterRequest;
import com.acme.risk.v1.RiskRegisterApprovalServiceGrpc;
import java.util.Map;
import java.util.function.Supplier;

/** Reads acme.payroll.v1.DeductionWorkflowService/StartDeductionWorkflow and hands what it keeps to the writer of its kind. */
final class ForwardDeductionWorkflowId {
    private ForwardDeductionWorkflowId() {}

    /** What the job keeps of each StartDeductionWorkflow response. */
    record Extract(String referenceId, String message) {}

    /** Where the job hands each item. */
    interface Writer {
        void deliver(Extract item);
    }

    /** Passes items to acme.documents.v1.DocumentQueryService. */
    static final class DocumentQueryWriter implements Writer {
        private final DocumentQueryServiceGrpc.DocumentQueryServiceBlockingStub stub;

        DocumentQueryWriter(ChannelRegistry channels) {
            this.stub = DocumentQueryServiceGrpc.newBlockingStub(channels.lookup("acme.documents.v1.DocumentQueryService"));
        }

        @Override
        public void deliver(Extract item) {
            stub.browseDocuments(BrowseDocumentsRequest.newBuilder()
                    .setPage(PageRequest.newBuilder().setPageToken(item.referenceId()))
                    .build());
        }
    }

    /** Hands items to acme.risk.v1.RiskRegisterApprovalService. */
    static final class RiskRegisterApprovalWriter implements Writer {
        private final RiskRegisterApprovalServiceGrpc.RiskRegisterApprovalServiceBlockingStub stub;

        RiskRegisterApprovalWriter(ChannelRegistry channels) {
            this.stub = RiskRegisterApprovalServiceGrpc.newBlockingStub(channels.lookup("acme.risk.v1.RiskRegisterApprovalService"));
        }

        @Override
        public void deliver(Extract item) {
            stub.escalateRiskRegister(EscalateRiskRegisterRequest.newBuilder()
                    .setDetails(EscalateRiskRegisterRequest.Details.newBuilder().setComment(item.referenceId()))
                    .build());
        }
    }

    /** Writes items to acme.forecasting.v1.DemandForecastQueryService. */
    static final class DemandForecastQueryWriter implements Writer {
        private final DemandForecastQueryServiceGrpc.DemandForecastQueryServiceBlockingStub stub;

        DemandForecastQueryWriter(ChannelRegistry channels) {
            this.stub = DemandForecastQueryServiceGrpc.newBlockingStub(channels.lookup("acme.forecasting.v1.DemandForecastQueryService"));
        }

        @Override
        public void deliver(Extract item) {
            stub.countDemandForecasts(CountDemandForecastsRequest.newBuilder()
                    .setPage(PageRequest.newBuilder().setPageToken(item.message()))
                    .setFilter(CountDemandForecastsRequest.Filter.newBuilder().setRegion(item.referenceId()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var upstream = DeductionWorkflowServiceGrpc.newBlockingStub(channels.lookup("acme.payroll.v1.DeductionWorkflowService"));
        var response = upstream.startDeductionWorkflow(StartDeductionWorkflowRequest.newBuilder().setReason("nightly-forward-deduction-workflow-id").build());
        Extract item = new Extract(
                Text.normalize(response.getOutcome().getReferenceId()),
                response.getOutcome().getMessage());
        Map<String, Supplier<Writer>> factories = Map.of(
                "document-query", () -> new DocumentQueryWriter(channels),
                "risk-register-approval", () -> new RiskRegisterApprovalWriter(channels),
                "demand-forecast-query", () -> new DemandForecastQueryWriter(channels));
        factories.get("document-query").get().deliver(item);
    }
}
