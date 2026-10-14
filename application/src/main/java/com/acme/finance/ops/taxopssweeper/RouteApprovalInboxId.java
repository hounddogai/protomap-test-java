package com.acme.finance.ops.taxopssweeper;

import com.acme.billing.v1.PaymentTerm;
import com.acme.billing.v1.PaymentTermValidationServiceGrpc;
import com.acme.billing.v1.ScorePaymentTermRequest;
import com.acme.customers.v1.CalculatePreferenceRequest;
import com.acme.customers.v1.Preference;
import com.acme.customers.v1.PreferenceCalculationServiceGrpc;
import com.acme.expenses.v1.ExpenseReportCalculationServiceGrpc;
import com.acme.expenses.v1.RecalculateExpenseReportsRequest;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.financeportal.v1.ApprovalInboxServiceGrpc;
import com.acme.financeportal.v1.CreateApprovalInboxRequest;

/** Reads acme.financeportal.v1.ApprovalInboxService/CreateApprovalInbox and hands what it keeps to the writer of its kind. */
final class RouteApprovalInboxId {
    private RouteApprovalInboxId() {}

    /** What the job keeps of each CreateApprovalInbox response. */
    record Snapshot(String approvalInboxId, String notes) {}

    /** Where the job hands each row. */
    interface Writer {
        void push(Snapshot row);
    }

    /** Writes rows to acme.billing.v1.PaymentTermValidationService. */
    static final class PaymentTermValidationWriter implements Writer {
        private final PaymentTermValidationServiceGrpc.PaymentTermValidationServiceBlockingStub stub;

        PaymentTermValidationWriter(ChannelRegistry channels) {
            this.stub = PaymentTermValidationServiceGrpc.newBlockingStub(channels.lookup("acme.billing.v1.PaymentTermValidationService"));
        }

        @Override
        public void push(Snapshot row) {
            stub.scorePaymentTerm(ScorePaymentTermRequest.newBuilder()
                    .setPaymentTerm(PaymentTerm.newBuilder().setName(row.notes()).setDescription(row.approvalInboxId()))
                    .build());
        }
    }

    /** Sends rows to acme.customers.v1.PreferenceCalculationService. */
    static final class PreferenceCalculationWriter implements Writer {
        private final PreferenceCalculationServiceGrpc.PreferenceCalculationServiceBlockingStub stub;

        PreferenceCalculationWriter(ChannelRegistry channels) {
            this.stub = PreferenceCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.customers.v1.PreferenceCalculationService"));
        }

        @Override
        public void push(Snapshot row) {
            stub.calculatePreference(CalculatePreferenceRequest.newBuilder()
                    .setPreference(Preference.newBuilder().setDescription(row.approvalInboxId()))
                    .build());
        }
    }

    /** Writes rows to acme.expenses.v1.ExpenseReportCalculationService. */
    static final class ExpenseReportCalculationWriter implements Writer {
        private final ExpenseReportCalculationServiceGrpc.ExpenseReportCalculationServiceBlockingStub stub;

        ExpenseReportCalculationWriter(ChannelRegistry channels) {
            this.stub = ExpenseReportCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.expenses.v1.ExpenseReportCalculationService"));
        }

        @Override
        public void push(Snapshot row) {
            stub.recalculateExpenseReports(RecalculateExpenseReportsRequest.newBuilder()
                    .setReason(row.approvalInboxId())
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var source = ApprovalInboxServiceGrpc.newBlockingStub(channels.lookup("acme.financeportal.v1.ApprovalInboxService"));
        var got = source.createApprovalInbox(CreateApprovalInboxRequest.newBuilder().setRequestId("primary-route-approval-inbox-id").build());
        Snapshot row = new Snapshot(
                Text.normalize(got.getApprovalInbox().getApprovalInboxId()),
                got.getApprovalInbox().getNotes());
        Writer[] chain = {
            new PaymentTermValidationWriter(channels),
            new PreferenceCalculationWriter(channels),
            new ExpenseReportCalculationWriter(channels)
        };
        chain[1].push(row);
    }
}
