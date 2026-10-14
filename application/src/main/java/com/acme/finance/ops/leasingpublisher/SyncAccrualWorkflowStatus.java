package com.acme.finance.ops.leasingpublisher;

import com.acme.accounting.v1.AccrualWorkflowServiceGrpc;
import com.acme.accounting.v1.SignalAccrualWorkflowRequest;
import com.acme.customers.v1.Preference;
import com.acme.customers.v1.PreferenceImportServiceGrpc;
import com.acme.customers.v1.ValidatePreferenceImportRequest;
import com.acme.expenses.v1.CommentExpenseReportApprovalRequest;
import com.acme.expenses.v1.ExpenseReportApprovalServiceGrpc;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.ratelimiting.v1.DeleteRateLimitRequest;
import com.acme.ratelimiting.v1.RateLimitServiceGrpc;

/** Reads acme.accounting.v1.AccrualWorkflowService/SignalAccrualWorkflow and hands what it keeps to the sink of its kind. */
final class SyncAccrualWorkflowStatus {
    private SyncAccrualWorkflowStatus() {}

    /** What the job keeps of each SignalAccrualWorkflow response. */
    record Extract(String status, String message, String notes) {}

    /** Hands each entry on, after noting it. */
    abstract static class Sink {
        final void apply(Extract entry) {
            System.out.println("handing off " + entry.status());
            perform(entry);
        }

        protected abstract void perform(Extract entry);
    }

    /** Hands entries to acme.expenses.v1.ExpenseReportApprovalService. */
    static final class ExpenseReportApprovalSink extends Sink {
        private final ExpenseReportApprovalServiceGrpc.ExpenseReportApprovalServiceBlockingStub stub;

        ExpenseReportApprovalSink(ChannelRegistry channels) {
            this.stub = ExpenseReportApprovalServiceGrpc.newBlockingStub(channels.lookup("acme.expenses.v1.ExpenseReportApprovalService"));
        }

        @Override
        protected void perform(Extract entry) {
            stub.commentExpenseReportApproval(CommentExpenseReportApprovalRequest.newBuilder()
                    .setReason(entry.message())
                    .build());
        }
    }

    /** Hands entries to acme.ratelimiting.v1.RateLimitService. */
    static final class RateLimitSink extends Sink {
        private final RateLimitServiceGrpc.RateLimitServiceBlockingStub stub;

        RateLimitSink(ChannelRegistry channels) {
            this.stub = RateLimitServiceGrpc.newBlockingStub(channels.lookup("acme.ratelimiting.v1.RateLimitService"));
        }

        @Override
        protected void perform(Extract entry) {
            stub.deleteRateLimit(DeleteRateLimitRequest.newBuilder()
                    .setRateLimitId(entry.message())
                    .setReason(entry.status())
                    .setEtag(entry.notes())
                    .build());
        }
    }

    /** Passes entries to acme.customers.v1.PreferenceImportService. */
    static final class PreferenceImportSink extends Sink {
        private final PreferenceImportServiceGrpc.PreferenceImportServiceBlockingStub stub;

        PreferenceImportSink(ChannelRegistry channels) {
            this.stub = PreferenceImportServiceGrpc.newBlockingStub(channels.lookup("acme.customers.v1.PreferenceImportService"));
        }

        @Override
        protected void perform(Extract entry) {
            stub.validatePreferenceImport(ValidatePreferenceImportRequest.newBuilder()
                    .setPreference(Preference.newBuilder().setName(entry.message()).setDescription(entry.notes()))
                    .setPreferenceId(entry.status())
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var source = AccrualWorkflowServiceGrpc.newBlockingStub(channels.lookup("acme.accounting.v1.AccrualWorkflowService"));
        var reply = source.signalAccrualWorkflow(SignalAccrualWorkflowRequest.newBuilder().setAccrualId("current-sync-accrual-workflow-status").build());
        Extract entry = new Extract(
                reply.getOutcome().getStatus(),
                Text.normalize(reply.getResult().getMessage()),
                reply.getAccrual().getNotes());
        Sink sink = new PreferenceImportSink(channels);
        sink.apply(entry);
    }
}
