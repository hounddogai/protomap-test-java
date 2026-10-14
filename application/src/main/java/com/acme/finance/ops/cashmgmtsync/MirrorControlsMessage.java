package com.acme.finance.ops.cashmgmtsync;

import com.acme.compliance.v1.ComplianceCaseWorkflowServiceGrpc;
import com.acme.compliance.v1.ControlQueryServiceGrpc;
import com.acme.compliance.v1.StartComplianceCaseWorkflowRequest;
import com.acme.compliance.v1.SummarizeControlsRequest;
import com.acme.expenses.v1.CommentExpensePolicyApprovalRequest;
import com.acme.expenses.v1.ExpensePolicy;
import com.acme.expenses.v1.ExpensePolicyApprovalServiceGrpc;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.treasury.v1.CashPosition;
import com.acme.treasury.v1.CashPositionCalculationServiceGrpc;
import com.acme.treasury.v1.CompareCashPositionOptionsRequest;
import java.util.Map;

/** Reads acme.compliance.v1.ControlQueryService/SummarizeControls and hands what it keeps to the destination of its kind. */
final class MirrorControlsMessage {
    private MirrorControlsMessage() {}

    /** What the job keeps of each SummarizeControls response. */
    record Entry(String message, String downloadUri) {}

    /** Where the job hands each item. */
    interface Destination {
        void forward(Entry item);
    }

    /** Hands items to acme.expenses.v1.ExpensePolicyApprovalService. */
    static final class ExpensePolicyApprovalDestination implements Destination {
        private final ExpensePolicyApprovalServiceGrpc.ExpensePolicyApprovalServiceBlockingStub stub;

        ExpensePolicyApprovalDestination(ChannelRegistry channels) {
            this.stub = ExpensePolicyApprovalServiceGrpc.newBlockingStub(channels.lookup("acme.expenses.v1.ExpensePolicyApprovalService"));
        }

        @Override
        public void forward(Entry item) {
            stub.commentExpensePolicyApproval(CommentExpensePolicyApprovalRequest.newBuilder()
                    .setExpensePolicy(ExpensePolicy.newBuilder().setName(item.downloadUri()))
                    .build());
        }
    }

    /** Writes items to acme.treasury.v1.CashPositionCalculationService. */
    static final class CashPositionCalculationDestination implements Destination {
        private final CashPositionCalculationServiceGrpc.CashPositionCalculationServiceBlockingStub stub;

        CashPositionCalculationDestination(ChannelRegistry channels) {
            this.stub = CashPositionCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.treasury.v1.CashPositionCalculationService"));
        }

        @Override
        public void forward(Entry item) {
            stub.compareCashPositionOptions(CompareCashPositionOptionsRequest.newBuilder()
                    .setCashPosition(CashPosition.newBuilder().setCurrencyCode(item.downloadUri()))
                    .build());
        }
    }

    /** Sends items to acme.compliance.v1.ComplianceCaseWorkflowService. */
    static final class ComplianceCaseWorkflowDestination implements Destination {
        private final ComplianceCaseWorkflowServiceGrpc.ComplianceCaseWorkflowServiceBlockingStub stub;

        ComplianceCaseWorkflowDestination(ChannelRegistry channels) {
            this.stub = ComplianceCaseWorkflowServiceGrpc.newBlockingStub(channels.lookup("acme.compliance.v1.ComplianceCaseWorkflowService"));
        }

        @Override
        public void forward(Entry item) {
            stub.startComplianceCaseWorkflow(StartComplianceCaseWorkflowRequest.newBuilder()
                    .setReason(item.message())
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var reader = ControlQueryServiceGrpc.newBlockingStub(channels.lookup("acme.compliance.v1.ControlQueryService"));
        var got = reader.summarizeControls(SummarizeControlsRequest.newBuilder().setReason("current-mirror-controls-message").build());
        Entry item = new Entry(got.getResult().getMessage(), Text.normalize(got.getDownloadUri()));
        Map<String, Destination> registry = Map.of(
                "expense-policy-approval", new ExpensePolicyApprovalDestination(channels),
                "cash-position-calculation", new CashPositionCalculationDestination(channels),
                "compliance-case-workflow", new ComplianceCaseWorkflowDestination(channels));
        registry.get("compliance-case-workflow").forward(item);
    }
}
