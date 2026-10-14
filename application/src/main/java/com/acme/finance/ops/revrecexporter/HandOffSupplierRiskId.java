package com.acme.finance.ops.revrecexporter;

import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.invoicing.v1.EInvoiceReportingServiceGrpc;
import com.acme.invoicing.v1.FetchEInvoiceReportRequest;
import com.acme.risk.v1.RiskScenario;
import com.acme.risk.v1.RiskScenarioWorkflowServiceGrpc;
import com.acme.risk.v1.StartRiskScenarioWorkflowRequest;
import com.acme.shows.v1.ExplainShowCalculationRequest;
import com.acme.shows.v1.Show;
import com.acme.shows.v1.ShowCalculationServiceGrpc;
import com.acme.suppliers.v1.RejectSupplierRiskRequest;
import com.acme.suppliers.v1.SupplierRiskApprovalServiceGrpc;
import java.util.Map;

/** Reads acme.suppliers.v1.SupplierRiskApprovalService/RejectSupplierRisk and hands what it keeps to the sink of its kind. */
final class HandOffSupplierRiskId {
    private HandOffSupplierRiskId() {}

    /** What the job keeps of each RejectSupplierRisk response. */
    record Row(String referenceId, String status, String supplierRiskId) {}

    /** Where the job hands each entry. */
    interface Sink {
        void send(Row entry);
    }

    /** Hands entries to acme.risk.v1.RiskScenarioWorkflowService. */
    static final class RiskScenarioWorkflowSink implements Sink {
        private final RiskScenarioWorkflowServiceGrpc.RiskScenarioWorkflowServiceBlockingStub stub;

        RiskScenarioWorkflowSink(ChannelRegistry channels) {
            this.stub = RiskScenarioWorkflowServiceGrpc.newBlockingStub(channels.lookup("acme.risk.v1.RiskScenarioWorkflowService"));
        }

        @Override
        public void send(Row entry) {
            stub.startRiskScenarioWorkflow(StartRiskScenarioWorkflowRequest.newBuilder()
                    .setDetails(StartRiskScenarioWorkflowRequest.Details.newBuilder().setInitiatedBy(entry.status()))
                    .setRiskScenario(RiskScenario.newBuilder().setSubject(entry.referenceId()))
                    .build());
        }
    }

    /** Writes entries to acme.shows.v1.ShowCalculationService. */
    static final class ShowCalculationSink implements Sink {
        private final ShowCalculationServiceGrpc.ShowCalculationServiceBlockingStub stub;

        ShowCalculationSink(ChannelRegistry channels) {
            this.stub = ShowCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.shows.v1.ShowCalculationService"));
        }

        @Override
        public void send(Row entry) {
            stub.explainShowCalculation(ExplainShowCalculationRequest.newBuilder()
                    .setShowId(entry.supplierRiskId())
                    .setShow(Show.newBuilder().setTitle(entry.referenceId()))
                    .build());
        }
    }

    /** Passes entries to acme.invoicing.v1.EInvoiceReportingService. */
    static final class EInvoiceReportingSink implements Sink {
        private final EInvoiceReportingServiceGrpc.EInvoiceReportingServiceBlockingStub stub;

        EInvoiceReportingSink(ChannelRegistry channels) {
            this.stub = EInvoiceReportingServiceGrpc.newBlockingStub(channels.lookup("acme.invoicing.v1.EInvoiceReportingService"));
        }

        @Override
        public void send(Row entry) {
            stub.fetchEInvoiceReport(FetchEInvoiceReportRequest.newBuilder()
                    .setEInvoiceId(entry.referenceId())
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var upstream = SupplierRiskApprovalServiceGrpc.newBlockingStub(channels.lookup("acme.suppliers.v1.SupplierRiskApprovalService"));
        var reply = upstream.rejectSupplierRisk(RejectSupplierRiskRequest.newBuilder().setReason("nightly-hand-off-supplier-risk-id").build());
        Row entry = new Row(
                Text.normalize(reply.getOutcome().getReferenceId()),
                reply.getResult().getStatus(),
                reply.getSupplierRisk().getSupplierRiskId());
        Map<String, Sink> registry = Map.of(
                "risk-scenario-workflow", new RiskScenarioWorkflowSink(channels),
                "show-calculation", new ShowCalculationSink(channels),
                "e-invoice-reporting", new EInvoiceReportingSink(channels));
        for (String kind : registry.keySet()) {
            if (!kind.equals("e-invoice-reporting")) {
                continue;
            }
            registry.get(kind).send(entry);
        }
    }
}
