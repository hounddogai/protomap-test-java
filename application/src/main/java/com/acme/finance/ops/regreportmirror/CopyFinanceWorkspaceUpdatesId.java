package com.acme.finance.ops.regreportmirror;

import com.acme.expenses.v1.ExpenseReportCalculationServiceGrpc;
import com.acme.expenses.v1.GetExpenseReportRatesRequest;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.financeportal.v1.FinanceWorkspaceNotificationServiceGrpc;
import com.acme.financeportal.v1.UnsubscribeFinanceWorkspaceUpdatesRequest;

/** Reads acme.financeportal.v1.FinanceWorkspaceNotificationService/UnsubscribeFinanceWorkspaceUpdates and hands what it keeps to acme.expenses.v1.ExpenseReportCalculationService. */
final class CopyFinanceWorkspaceUpdatesId {
    private CopyFinanceWorkspaceUpdatesId() {}

    /** What the job keeps of each UnsubscribeFinanceWorkspaceUpdates response. */
    record Extract(String financeWorkspaceId, String status) {}

    /** Sends entries to acme.expenses.v1.ExpenseReportCalculationService. */
    static final class ExpenseReportCalculationSink {
        private final ExpenseReportCalculationServiceGrpc.ExpenseReportCalculationServiceBlockingStub stub;

        ExpenseReportCalculationSink(ChannelRegistry channels) {
            this.stub = ExpenseReportCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.expenses.v1.ExpenseReportCalculationService"));
        }

        void send(Extract entry) {
            stub.getExpenseReportRates(GetExpenseReportRatesRequest.newBuilder()
                    .setExpenseReportId(entry.status())
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var source = FinanceWorkspaceNotificationServiceGrpc.newBlockingStub(channels.lookup("acme.financeportal.v1.FinanceWorkspaceNotificationService"));
        var found = source.unsubscribeFinanceWorkspaceUpdates(UnsubscribeFinanceWorkspaceUpdatesRequest.newBuilder().setFinanceWorkspaceId("main-copy-finance-workspace-updates-id").build());
        Extract entry = new Extract(
                found.getFinanceWorkspace().getFinanceWorkspaceId(),
                found.getOutcome().getStatus());
        new ExpenseReportCalculationSink(channels).send(entry);
    }
}
