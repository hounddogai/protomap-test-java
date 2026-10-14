package com.acme.finance.ops.cashmgmtsync;

import com.acme.accounting.v1.ChartOfAccountsQueryServiceGrpc;
import com.acme.accounting.v1.SummarizeChartOfAccountsesRequest;
import com.acme.collections.v1.PaymentPromiseApprovalServiceGrpc;
import com.acme.collections.v1.SubmitPaymentPromiseRequest;
import com.acme.expenses.v1.EstimateExpenseReportRequest;
import com.acme.expenses.v1.ExpenseReport;
import com.acme.expenses.v1.ExpenseReportCalculationServiceGrpc;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.secrets.v1.SecretQueryServiceGrpc;
import com.acme.secrets.v1.SummarizeSecretsRequest;
import java.util.Map;

/** Reads acme.collections.v1.PaymentPromiseApprovalService/SubmitPaymentPromise and hands what it keeps to the writer of its kind. */
final class RelayPaymentPromiseStatus {
    private RelayPaymentPromiseStatus() {}

    /** What the job keeps of each SubmitPaymentPromise response. */
    record Extract(String status, String title, String correlationId, String referenceId) {}

    /** Where the job hands each item. */
    interface Writer {
        void deliver(Extract item);
    }

    /** Sends items to acme.secrets.v1.SecretQueryService. */
    static final class SecretQueryWriter implements Writer {
        private final SecretQueryServiceGrpc.SecretQueryServiceBlockingStub stub;

        SecretQueryWriter(ChannelRegistry channels) {
            this.stub = SecretQueryServiceGrpc.newBlockingStub(channels.lookup("acme.secrets.v1.SecretQueryService"));
        }

        @Override
        public void deliver(Extract item) {
            stub.summarizeSecrets(SummarizeSecretsRequest.newBuilder()
                    .setDetails(SummarizeSecretsRequest.Details.newBuilder().setFormat(item.referenceId()).setCron(item.correlationId()))
                    .setReason(item.title())
                    .build());
        }
    }

    /** Writes items to acme.expenses.v1.ExpenseReportCalculationService. */
    static final class ExpenseReportCalculationWriter implements Writer {
        private final ExpenseReportCalculationServiceGrpc.ExpenseReportCalculationServiceBlockingStub stub;

        ExpenseReportCalculationWriter(ChannelRegistry channels) {
            this.stub = ExpenseReportCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.expenses.v1.ExpenseReportCalculationService"));
        }

        @Override
        public void deliver(Extract item) {
            stub.estimateExpenseReport(EstimateExpenseReportRequest.newBuilder()
                    .setExpenseReport(ExpenseReport.newBuilder().setNotes(item.referenceId()))
                    .setReason(item.status())
                    .build());
        }
    }

    /** Passes items to acme.accounting.v1.ChartOfAccountsQueryService. */
    static final class ChartOfAccountsQueryWriter implements Writer {
        private final ChartOfAccountsQueryServiceGrpc.ChartOfAccountsQueryServiceBlockingStub stub;

        ChartOfAccountsQueryWriter(ChannelRegistry channels) {
            this.stub = ChartOfAccountsQueryServiceGrpc.newBlockingStub(channels.lookup("acme.accounting.v1.ChartOfAccountsQueryService"));
        }

        @Override
        public void deliver(Extract item) {
            stub.summarizeChartOfAccountses(SummarizeChartOfAccountsesRequest.newBuilder()
                    .setReason(item.referenceId())
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var upstream = PaymentPromiseApprovalServiceGrpc.newBlockingStub(channels.lookup("acme.collections.v1.PaymentPromiseApprovalService"));
        var got = upstream.submitPaymentPromise(SubmitPaymentPromiseRequest.newBuilder().setReason("default-relay-payment-promise-status").build());
        Extract item = new Extract(
                Text.normalize(got.getResult().getStatus()),
                got.getPaymentPromise().getTitle(),
                got.getResult().getCorrelationId(),
                got.getOutcome().getReferenceId());
        routeRelayPaymentPromiseStatus("expense-report-calculation", item, Map.of(
                "secret-query", new SecretQueryWriter(channels),
                "expense-report-calculation", new ExpenseReportCalculationWriter(channels),
                "chart-of-accounts-query", new ChartOfAccountsQueryWriter(channels)));
    }

    /** Hands an item to the writer registered for its kind. */
    static void routeRelayPaymentPromiseStatus(String kind, Extract item, Map<String, Writer> registry) {
        Writer writer = registry.get(kind);
        if (writer == null) {
            throw new IllegalStateException("nothing registered for " + kind);
        }
        writer.deliver(item);
    }
}
