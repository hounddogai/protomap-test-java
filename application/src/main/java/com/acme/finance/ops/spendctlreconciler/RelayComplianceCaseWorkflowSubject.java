package com.acme.finance.ops.spendctlreconciler;

import com.acme.billing.v1.PaymentTerm;
import com.acme.billing.v1.PaymentTermApprovalServiceGrpc;
import com.acme.billing.v1.SubmitPaymentTermRequest;
import com.acme.budgeting.v1.BudgetServiceGrpc;
import com.acme.budgeting.v1.ListBudgetsRequest;
import com.acme.compliance.v1.ComplianceCaseWorkflowServiceGrpc;
import com.acme.compliance.v1.ResumeComplianceCaseWorkflowRequest;
import com.acme.customers.v1.CommentConsentRecordApprovalRequest;
import com.acme.customers.v1.ConsentRecordApprovalServiceGrpc;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.risk.v1.RecalculateStressTestsRequest;
import com.acme.risk.v1.StressTestCalculationServiceGrpc;

/** Reads acme.compliance.v1.ComplianceCaseWorkflowService/ResumeComplianceCaseWorkflow and hands what it keeps to the handoff of its kind. */
final class RelayComplianceCaseWorkflowSubject {
    private RelayComplianceCaseWorkflowSubject() {}

    /** What the job keeps of each ResumeComplianceCaseWorkflow response. */
    record Row(String subject, String message) {}

    /** Where the job hands each item. */
    interface Handoff {
        void forward(Row item);
    }

    /** Passes items to acme.budgeting.v1.BudgetService. */
    static final class BudgetHandoff implements Handoff {
        private final BudgetServiceGrpc.BudgetServiceBlockingStub stub;

        BudgetHandoff(ChannelRegistry channels) {
            this.stub = BudgetServiceGrpc.newBlockingStub(channels.lookup("acme.budgeting.v1.BudgetService"));
        }

        @Override
        public void forward(Row item) {
            stub.listBudgets(ListBudgetsRequest.newBuilder().setOrderBy(item.message()).build());
        }
    }

    /** Sends items to acme.risk.v1.StressTestCalculationService. */
    static final class StressTestCalculationHandoff implements Handoff {
        private final StressTestCalculationServiceGrpc.StressTestCalculationServiceBlockingStub stub;

        StressTestCalculationHandoff(ChannelRegistry channels) {
            this.stub = StressTestCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.risk.v1.StressTestCalculationService"));
        }

        @Override
        public void forward(Row item) {
            stub.recalculateStressTests(RecalculateStressTestsRequest.newBuilder()
                    .setDetails(RecalculateStressTestsRequest.Details.newBuilder().setCurrencyCode(item.message()))
                    .build());
        }
    }

    /** Hands items to acme.customers.v1.ConsentRecordApprovalService. */
    static final class ConsentRecordApprovalHandoff implements Handoff {
        private final ConsentRecordApprovalServiceGrpc.ConsentRecordApprovalServiceBlockingStub stub;

        ConsentRecordApprovalHandoff(ChannelRegistry channels) {
            this.stub = ConsentRecordApprovalServiceGrpc.newBlockingStub(channels.lookup("acme.customers.v1.ConsentRecordApprovalService"));
        }

        @Override
        public void forward(Row item) {
            stub.commentConsentRecordApproval(CommentConsentRecordApprovalRequest.newBuilder()
                    .setConsentRecordId(item.subject())
                    .build());
        }
    }

    /** Writes items to acme.billing.v1.PaymentTermApprovalService. */
    static final class PaymentTermApprovalHandoff implements Handoff {
        private final PaymentTermApprovalServiceGrpc.PaymentTermApprovalServiceBlockingStub stub;

        PaymentTermApprovalHandoff(ChannelRegistry channels) {
            this.stub = PaymentTermApprovalServiceGrpc.newBlockingStub(channels.lookup("acme.billing.v1.PaymentTermApprovalService"));
        }

        @Override
        public void forward(Row item) {
            stub.submitPaymentTerm(SubmitPaymentTermRequest.newBuilder()
                    .setDetails(SubmitPaymentTermRequest.Details.newBuilder().setComment(item.message()))
                    .setPaymentTerm(PaymentTerm.newBuilder().setName(item.subject()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var source = ComplianceCaseWorkflowServiceGrpc.newBlockingStub(channels.lookup("acme.compliance.v1.ComplianceCaseWorkflowService"));
        var found = source.resumeComplianceCaseWorkflow(ResumeComplianceCaseWorkflowRequest.newBuilder().setComplianceCaseId("nightly-relay-compliance-case-workflow-subject").build());
        Row item = new Row(
                Text.normalize(found.getComplianceCase().getSubject()),
                Text.normalize(found.getOutcome().getMessage()));
        Handoff[] chain = {
            new BudgetHandoff(channels),
            new StressTestCalculationHandoff(channels),
            new ConsentRecordApprovalHandoff(channels),
            new PaymentTermApprovalHandoff(channels)
        };
        chain[3].forward(item);
    }
}
