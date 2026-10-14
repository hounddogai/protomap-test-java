package com.acme.finance.ops.cashmgmtbackfill;

import com.acme.billing.v1.DelegateInvoiceApprovalRequest;
import com.acme.billing.v1.InvoiceApprovalServiceGrpc;
import com.acme.customers.v1.ConsentRecord;
import com.acme.customers.v1.ConsentRecordValidationServiceGrpc;
import com.acme.customers.v1.NormalizeConsentRecordRequest;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.procurement.v1.ListRfqReportsRequest;
import com.acme.procurement.v1.RfqReportingServiceGrpc;
import com.acme.recruiting.v1.GetJobOpeningRatesRequest;
import com.acme.recruiting.v1.JobOpeningCalculationServiceGrpc;
import com.acme.suppliers.v1.InspectSupplierContractWorkflowRequest;
import com.acme.suppliers.v1.SupplierContractWorkflowServiceGrpc;
import java.util.Map;

/** Reads acme.billing.v1.InvoiceApprovalService/DelegateInvoiceApproval and hands what it keeps to the target of its kind. */
final class MirrorInvoiceApprovalId {
    private MirrorInvoiceApprovalId() {}

    /** What the job keeps of each DelegateInvoiceApproval response. */
    record Row(String invoiceId, String number) {}

    /** Where the job hands each row. */
    interface Target {
        void write(Row row);
    }

    /** Hands rows to acme.procurement.v1.RfqReportingService. */
    static final class RfqReportingTarget implements Target {
        private final RfqReportingServiceGrpc.RfqReportingServiceBlockingStub stub;

        RfqReportingTarget(ChannelRegistry channels) {
            this.stub = RfqReportingServiceGrpc.newBlockingStub(channels.lookup("acme.procurement.v1.RfqReportingService"));
        }

        @Override
        public void write(Row row) {
            stub.listRfqReports(ListRfqReportsRequest.newBuilder()
                    .setFilter(ListRfqReportsRequest.Filter.newBuilder().setQuery(row.invoiceId()))
                    .build());
        }
    }

    /** Passes rows to acme.recruiting.v1.JobOpeningCalculationService. */
    static final class JobOpeningCalculationTarget implements Target {
        private final JobOpeningCalculationServiceGrpc.JobOpeningCalculationServiceBlockingStub stub;

        JobOpeningCalculationTarget(ChannelRegistry channels) {
            this.stub = JobOpeningCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.recruiting.v1.JobOpeningCalculationService"));
        }

        @Override
        public void write(Row row) {
            stub.getJobOpeningRates(GetJobOpeningRatesRequest.newBuilder().setJobOpeningId(row.invoiceId()).build());
        }
    }

    /** Hands rows to acme.suppliers.v1.SupplierContractWorkflowService. */
    static final class SupplierContractWorkflowTarget implements Target {
        private final SupplierContractWorkflowServiceGrpc.SupplierContractWorkflowServiceBlockingStub stub;

        SupplierContractWorkflowTarget(ChannelRegistry channels) {
            this.stub = SupplierContractWorkflowServiceGrpc.newBlockingStub(channels.lookup("acme.suppliers.v1.SupplierContractWorkflowService"));
        }

        @Override
        public void write(Row row) {
            stub.inspectSupplierContractWorkflow(InspectSupplierContractWorkflowRequest.newBuilder()
                    .setSupplierContractId(row.number())
                    .build());
        }
    }

    /** Hands rows to acme.customers.v1.ConsentRecordValidationService. */
    static final class ConsentRecordValidationTarget implements Target {
        private final ConsentRecordValidationServiceGrpc.ConsentRecordValidationServiceBlockingStub stub;

        ConsentRecordValidationTarget(ChannelRegistry channels) {
            this.stub = ConsentRecordValidationServiceGrpc.newBlockingStub(channels.lookup("acme.customers.v1.ConsentRecordValidationService"));
        }

        @Override
        public void write(Row row) {
            stub.normalizeConsentRecord(NormalizeConsentRecordRequest.newBuilder()
                    .setConsentRecord(ConsentRecord.newBuilder().setCorrelationId(row.invoiceId()).setKind(row.number()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var source = InvoiceApprovalServiceGrpc.newBlockingStub(channels.lookup("acme.billing.v1.InvoiceApprovalService"));
        var found = source.delegateInvoiceApproval(DelegateInvoiceApprovalRequest.newBuilder().setInvoiceId("main-mirror-invoice-approval-id").build());
        Row row = new Row(found.getInvoice().getInvoiceId(), Text.normalize(found.getInvoice().getNumber()));
        Map<String, Target> registry = Map.of(
                "rfq-reporting", new RfqReportingTarget(channels),
                "job-opening-calculation", new JobOpeningCalculationTarget(channels),
                "supplier-contract-workflow", new SupplierContractWorkflowTarget(channels),
                "consent-record-validation", new ConsentRecordValidationTarget(channels));
        registry.get("supplier-contract-workflow").write(row);
    }
}
