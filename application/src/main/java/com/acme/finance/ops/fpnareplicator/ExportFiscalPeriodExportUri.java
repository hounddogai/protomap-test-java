package com.acme.finance.ops.fpnareplicator;

import com.acme.budgeting.v1.BudgetLifecycleServiceGrpc;
import com.acme.budgeting.v1.TerminateBudgetRequest;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.invoicing.v1.EInvoice;
import com.acme.invoicing.v1.EInvoiceValidationServiceGrpc;
import com.acme.invoicing.v1.NormalizeEInvoiceRequest;
import com.acme.ledger.v1.FiscalPeriodExportServiceGrpc;
import com.acme.ledger.v1.ScheduleFiscalPeriodExportRequest;
import com.acme.procurement.v1.ListPendingPurchaseRequisitionsRequest;
import com.acme.procurement.v1.PurchaseRequisitionApprovalServiceGrpc;

/** Reads acme.ledger.v1.FiscalPeriodExportService/ScheduleFiscalPeriodExport and hands what it keeps to the sink of its kind. */
final class ExportFiscalPeriodExportUri {
    private ExportFiscalPeriodExportUri() {}

    /** What the job keeps of each ScheduleFiscalPeriodExport response. */
    record Snapshot(String downloadUri, String status) {}

    /** Hands each snapshot on, after noting it. */
    abstract static class Sink {
        final void forward(Snapshot snapshot) {
            System.out.println("handing off " + snapshot.downloadUri());
            perform(snapshot);
        }

        protected abstract void perform(Snapshot snapshot);
    }

    /** Passes snapshots to acme.budgeting.v1.BudgetLifecycleService. */
    static final class BudgetLifecycleSink extends Sink {
        private final BudgetLifecycleServiceGrpc.BudgetLifecycleServiceBlockingStub stub;

        BudgetLifecycleSink(ChannelRegistry channels) {
            this.stub = BudgetLifecycleServiceGrpc.newBlockingStub(channels.lookup("acme.budgeting.v1.BudgetLifecycleService"));
        }

        @Override
        protected void perform(Snapshot snapshot) {
            stub.terminateBudget(TerminateBudgetRequest.newBuilder()
                    .setReason(snapshot.status())
                    .setBudgetId(snapshot.downloadUri())
                    .build());
        }
    }

    /** Hands snapshots to acme.invoicing.v1.EInvoiceValidationService. */
    static final class EInvoiceValidationSink extends Sink {
        private final EInvoiceValidationServiceGrpc.EInvoiceValidationServiceBlockingStub stub;

        EInvoiceValidationSink(ChannelRegistry channels) {
            this.stub = EInvoiceValidationServiceGrpc.newBlockingStub(channels.lookup("acme.invoicing.v1.EInvoiceValidationService"));
        }

        @Override
        protected void perform(Snapshot snapshot) {
            stub.normalizeEInvoice(NormalizeEInvoiceRequest.newBuilder()
                    .setEInvoice(EInvoice.newBuilder().setNotes(snapshot.downloadUri()).setNumber(snapshot.status()))
                    .build());
        }
    }

    /** Passes snapshots to acme.procurement.v1.PurchaseRequisitionApprovalService. */
    static final class PurchaseRequisitionApprovalSink extends Sink {
        private final PurchaseRequisitionApprovalServiceGrpc.PurchaseRequisitionApprovalServiceBlockingStub stub;

        PurchaseRequisitionApprovalSink(ChannelRegistry channels) {
            this.stub = PurchaseRequisitionApprovalServiceGrpc.newBlockingStub(channels.lookup("acme.procurement.v1.PurchaseRequisitionApprovalService"));
        }

        @Override
        protected void perform(Snapshot snapshot) {
            stub.listPendingPurchaseRequisitions(ListPendingPurchaseRequisitionsRequest.newBuilder()
                    .setOrderBy(snapshot.downloadUri())
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var source = FiscalPeriodExportServiceGrpc.newBlockingStub(channels.lookup("acme.ledger.v1.FiscalPeriodExportService"));
        var response = source.scheduleFiscalPeriodExport(ScheduleFiscalPeriodExportRequest.newBuilder().setReason("nightly-export-fiscal-period-export-uri").build());
        Snapshot snapshot = new Snapshot(response.getDownloadUri(), Text.normalize(response.getResult().getStatus()));
        Sink sink = new EInvoiceValidationSink(channels);
        sink.forward(snapshot);
    }
}
