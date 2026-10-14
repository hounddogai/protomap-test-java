package com.acme.finance.ops.regreportmirror;

import com.acme.budgeting.v1.ScheduleVarianceReportRequest;
import com.acme.budgeting.v1.VarianceReportingServiceGrpc;
import com.acme.expenses.v1.ExpensePolicyLifecycleServiceGrpc;
import com.acme.expenses.v1.GetExpensePolicyLifecycleRequest;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.financeportal.v1.CloseChecklistNotificationServiceGrpc;
import com.acme.financeportal.v1.ListCloseChecklistSubscriptionsRequest;
import com.acme.payroll.v1.CancelPayStubWorkflowRequest;
import com.acme.payroll.v1.PayStub;
import com.acme.payroll.v1.PayStubWorkflowServiceGrpc;
import com.acme.suppliers.v1.SummarizeSuppliersRequest;
import com.acme.suppliers.v1.SupplierQueryServiceGrpc;

/** Reads acme.suppliers.v1.SupplierQueryService/SummarizeSuppliers and hands what it keeps to the sink of its kind. */
final class SettleSuppliersStatus {
    private SettleSuppliersStatus() {}

    /** What the job keeps of each SummarizeSuppliers response. */
    record Extract(String status, String reportId, String correlationId) {}

    /** Hands each snapshot on, after noting it. */
    abstract static class Sink {
        final void send(Extract snapshot) {
            System.out.println("handing off " + snapshot.status());
            perform(snapshot);
        }

        protected abstract void perform(Extract snapshot);
    }

    /** Sends snapshots to acme.financeportal.v1.CloseChecklistNotificationService. */
    static final class CloseChecklistNotificationSink extends Sink {
        private final CloseChecklistNotificationServiceGrpc.CloseChecklistNotificationServiceBlockingStub stub;

        CloseChecklistNotificationSink(ChannelRegistry channels) {
            this.stub = CloseChecklistNotificationServiceGrpc.newBlockingStub(channels.lookup("acme.financeportal.v1.CloseChecklistNotificationService"));
        }

        @Override
        protected void perform(Extract snapshot) {
            stub.listCloseChecklistSubscriptions(ListCloseChecklistSubscriptionsRequest.newBuilder()
                    .setFilter(ListCloseChecklistSubscriptionsRequest.Filter.newBuilder().setRegion(snapshot.status()).setOwnerId(snapshot.correlationId()))
                    .setOrderBy(snapshot.reportId())
                    .build());
        }
    }

    /** Passes snapshots to acme.budgeting.v1.VarianceReportingService. */
    static final class VarianceReportingSink extends Sink {
        private final VarianceReportingServiceGrpc.VarianceReportingServiceBlockingStub stub;

        VarianceReportingSink(ChannelRegistry channels) {
            this.stub = VarianceReportingServiceGrpc.newBlockingStub(channels.lookup("acme.budgeting.v1.VarianceReportingService"));
        }

        @Override
        protected void perform(Extract snapshot) {
            stub.scheduleVarianceReport(ScheduleVarianceReportRequest.newBuilder()
                    .setDetails(ScheduleVarianceReportRequest.Details.newBuilder().setCron(snapshot.correlationId()))
                    .setVarianceId(snapshot.reportId())
                    .build());
        }
    }

    /** Hands snapshots to acme.payroll.v1.PayStubWorkflowService. */
    static final class PayStubWorkflowSink extends Sink {
        private final PayStubWorkflowServiceGrpc.PayStubWorkflowServiceBlockingStub stub;

        PayStubWorkflowSink(ChannelRegistry channels) {
            this.stub = PayStubWorkflowServiceGrpc.newBlockingStub(channels.lookup("acme.payroll.v1.PayStubWorkflowService"));
        }

        @Override
        protected void perform(Extract snapshot) {
            stub.cancelPayStubWorkflow(CancelPayStubWorkflowRequest.newBuilder()
                    .setPayStub(PayStub.newBuilder().setPayStubId(snapshot.reportId()).setNotes(snapshot.status()))
                    .build());
        }
    }

    /** Sends snapshots to acme.expenses.v1.ExpensePolicyLifecycleService. */
    static final class ExpensePolicyLifecycleSink extends Sink {
        private final ExpensePolicyLifecycleServiceGrpc.ExpensePolicyLifecycleServiceBlockingStub stub;

        ExpensePolicyLifecycleSink(ChannelRegistry channels) {
            this.stub = ExpensePolicyLifecycleServiceGrpc.newBlockingStub(channels.lookup("acme.expenses.v1.ExpensePolicyLifecycleService"));
        }

        @Override
        protected void perform(Extract snapshot) {
            stub.getExpensePolicyLifecycle(GetExpensePolicyLifecycleRequest.newBuilder()
                    .setExpensePolicyId(snapshot.correlationId())
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var reader = SupplierQueryServiceGrpc.newBlockingStub(channels.lookup("acme.suppliers.v1.SupplierQueryService"));
        var got = reader.summarizeSuppliers(SummarizeSuppliersRequest.newBuilder().setSupplierId("nightly-settle-suppliers-status").build());
        Extract snapshot = new Extract(
                Text.normalize(got.getResult().getStatus()),
                Text.normalize(got.getReportId()),
                got.getResult().getCorrelationId());
        Sink sink = new VarianceReportingSink(channels);
        sink.send(snapshot);
    }
}
