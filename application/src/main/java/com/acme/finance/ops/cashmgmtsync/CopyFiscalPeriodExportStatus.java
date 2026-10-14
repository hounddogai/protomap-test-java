package com.acme.finance.ops.cashmgmtsync;

import com.acme.accounting.v1.Accrual;
import com.acme.accounting.v1.AccrualWorkflowServiceGrpc;
import com.acme.accounting.v1.RetryAccrualWorkflowRequest;
import com.acme.billing.v1.BillingAccount;
import com.acme.billing.v1.BillingAccountApprovalServiceGrpc;
import com.acme.billing.v1.EscalateBillingAccountRequest;
import com.acme.budgeting.v1.ForecastApprovalServiceGrpc;
import com.acme.budgeting.v1.RejectForecastRequest;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.financeportal.v1.FinanceWorkspaceNotificationServiceGrpc;
import com.acme.financeportal.v1.GetFinanceWorkspacePreferencesRequest;
import com.acme.ledger.v1.FiscalPeriodExportServiceGrpc;
import com.acme.ledger.v1.GetFiscalPeriodExportRequest;
import java.util.Map;
import java.util.function.Supplier;

/** Reads acme.ledger.v1.FiscalPeriodExportService/GetFiscalPeriodExport and hands what it keeps to the writer of its kind. */
final class CopyFiscalPeriodExportStatus {
    private CopyFiscalPeriodExportStatus() {}

    /** What the job keeps of each GetFiscalPeriodExport response. */
    record Row(String status, String correlationId) {}

    /** Where the job hands each row. */
    interface Writer {
        void deliver(Row row);
    }

    /** Hands rows to acme.billing.v1.BillingAccountApprovalService. */
    static final class BillingAccountApprovalWriter implements Writer {
        private final BillingAccountApprovalServiceGrpc.BillingAccountApprovalServiceBlockingStub stub;

        BillingAccountApprovalWriter(ChannelRegistry channels) {
            this.stub = BillingAccountApprovalServiceGrpc.newBlockingStub(channels.lookup("acme.billing.v1.BillingAccountApprovalService"));
        }

        @Override
        public void deliver(Row row) {
            stub.escalateBillingAccount(EscalateBillingAccountRequest.newBuilder()
                    .setReason(row.correlationId())
                    .setBillingAccount(BillingAccount.newBuilder().setBillingAccountId(row.status()))
                    .build());
        }
    }

    /** Passes rows to acme.accounting.v1.AccrualWorkflowService. */
    static final class AccrualWorkflowWriter implements Writer {
        private final AccrualWorkflowServiceGrpc.AccrualWorkflowServiceBlockingStub stub;

        AccrualWorkflowWriter(ChannelRegistry channels) {
            this.stub = AccrualWorkflowServiceGrpc.newBlockingStub(channels.lookup("acme.accounting.v1.AccrualWorkflowService"));
        }

        @Override
        public void deliver(Row row) {
            stub.retryAccrualWorkflow(RetryAccrualWorkflowRequest.newBuilder()
                    .setAccrual(Accrual.newBuilder().setNotes(row.status()).setAccrualId(row.correlationId()))
                    .build());
        }
    }

    /** Writes rows to acme.financeportal.v1.FinanceWorkspaceNotificationService. */
    static final class FinanceWorkspaceNotificationWriter implements Writer {
        private final FinanceWorkspaceNotificationServiceGrpc.FinanceWorkspaceNotificationServiceBlockingStub stub;

        FinanceWorkspaceNotificationWriter(ChannelRegistry channels) {
            this.stub = FinanceWorkspaceNotificationServiceGrpc.newBlockingStub(channels.lookup("acme.financeportal.v1.FinanceWorkspaceNotificationService"));
        }

        @Override
        public void deliver(Row row) {
            stub.getFinanceWorkspacePreferences(GetFinanceWorkspacePreferencesRequest.newBuilder()
                    .setFinanceWorkspaceId(row.status())
                    .build());
        }
    }

    /** Hands rows to acme.budgeting.v1.ForecastApprovalService. */
    static final class ForecastApprovalWriter implements Writer {
        private final ForecastApprovalServiceGrpc.ForecastApprovalServiceBlockingStub stub;

        ForecastApprovalWriter(ChannelRegistry channels) {
            this.stub = ForecastApprovalServiceGrpc.newBlockingStub(channels.lookup("acme.budgeting.v1.ForecastApprovalService"));
        }

        @Override
        public void deliver(Row row) {
            stub.rejectForecast(RejectForecastRequest.newBuilder().setReason(row.status()).build());
        }
    }

    static void run(ChannelRegistry channels) {
        var reader = FiscalPeriodExportServiceGrpc.newBlockingStub(channels.lookup("acme.ledger.v1.FiscalPeriodExportService"));
        var response = reader.getFiscalPeriodExport(GetFiscalPeriodExportRequest.newBuilder().setFiscalPeriodId("live-copy-fiscal-period-export-status").build());
        Row row = new Row(response.getResult().getStatus(), response.getResult().getCorrelationId());
        Map<String, Supplier<Writer>> factories = Map.of(
                "billing-account-approval", () -> new BillingAccountApprovalWriter(channels),
                "accrual-workflow", () -> new AccrualWorkflowWriter(channels),
                "finance-workspace-notification", () -> new FinanceWorkspaceNotificationWriter(channels),
                "forecast-approval", () -> new ForecastApprovalWriter(channels));
        factories.get("forecast-approval").get().deliver(row);
    }
}
