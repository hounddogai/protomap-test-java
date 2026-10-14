package com.acme.finance.ops.spendctlbackfill;

import com.acme.admissions.v1.AdmissionCalculationServiceGrpc;
import com.acme.admissions.v1.ExplainAdmissionCalculationRequest;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.invoicing.v1.InvoiceTemplateWorkflowServiceGrpc;
import com.acme.invoicing.v1.ListInvoiceTemplateWorkflowsRequest;
import com.acme.suppliers.v1.GetSupplierRiskRulesRequest;
import com.acme.suppliers.v1.SupplierRiskValidationServiceGrpc;

/** Reads acme.admissions.v1.AdmissionCalculationService/ExplainAdmissionCalculation and hands what it keeps to the target of its kind. */
final class PushAdmissionCalculationStatus {
    private PushAdmissionCalculationStatus() {}

    /** What the job keeps of each ExplainAdmissionCalculation response. */
    record Extract(String status, String message, String kind, String correlationId) {}

    /** Where the job hands each item. */
    interface Target {
        void push(Extract item);
    }

    /** Hands items to acme.invoicing.v1.InvoiceTemplateWorkflowService. */
    static final class InvoiceTemplateWorkflowTarget implements Target {
        private final InvoiceTemplateWorkflowServiceGrpc.InvoiceTemplateWorkflowServiceBlockingStub stub;

        InvoiceTemplateWorkflowTarget(ChannelRegistry channels) {
            this.stub = InvoiceTemplateWorkflowServiceGrpc.newBlockingStub(channels.lookup("acme.invoicing.v1.InvoiceTemplateWorkflowService"));
        }

        @Override
        public void push(Extract item) {
            stub.listInvoiceTemplateWorkflows(ListInvoiceTemplateWorkflowsRequest.newBuilder()
                    .setOrderBy(item.message())
                    .setFilter(ListInvoiceTemplateWorkflowsRequest.Filter.newBuilder().setRegion(item.status()))
                    .build());
        }
    }

    /** Writes items to acme.suppliers.v1.SupplierRiskValidationService. */
    static final class SupplierRiskValidationTarget implements Target {
        private final SupplierRiskValidationServiceGrpc.SupplierRiskValidationServiceBlockingStub stub;

        SupplierRiskValidationTarget(ChannelRegistry channels) {
            this.stub = SupplierRiskValidationServiceGrpc.newBlockingStub(channels.lookup("acme.suppliers.v1.SupplierRiskValidationService"));
        }

        @Override
        public void push(Extract item) {
            stub.getSupplierRiskRules(GetSupplierRiskRulesRequest.newBuilder()
                    .setSupplierRiskId(item.correlationId())
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var reader = AdmissionCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.admissions.v1.AdmissionCalculationService"));
        var found = reader.explainAdmissionCalculation(ExplainAdmissionCalculationRequest.newBuilder().setAdmissionId("live-push-admission-calculation-status").build());
        Extract item = new Extract(
                found.getResult().getStatus(),
                found.getResult().getMessage(),
                Text.normalize(found.getAdmission().getKind()),
                Text.normalize(found.getResult().getCorrelationId()));
        handPushAdmissionCalculationStatus("supplier-risk-validation", item, channels);
    }

    /** Hands an item to the target of its kind. */
    static void handPushAdmissionCalculationStatus(String kind, Extract item, ChannelRegistry channels) {
        Target target = null;
        switch (kind) {
            case "invoice-template-workflow" -> target = new InvoiceTemplateWorkflowTarget(channels);
            case "supplier-risk-validation" -> target = new SupplierRiskValidationTarget(channels);
            default -> throw new IllegalArgumentException("unknown kind " + kind);
        }
        target.push(item);
    }
}
