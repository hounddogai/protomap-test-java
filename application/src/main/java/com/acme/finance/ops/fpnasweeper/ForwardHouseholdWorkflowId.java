package com.acme.finance.ops.fpnasweeper;

import com.acme.compliance.v1.ComplianceCaseWorkflowServiceGrpc;
import com.acme.compliance.v1.ControlQueryServiceGrpc;
import com.acme.compliance.v1.CountControlsRequest;
import com.acme.compliance.v1.ListComplianceCaseWorkflowsRequest;
import com.acme.customers.v1.HouseholdWorkflowServiceGrpc;
import com.acme.customers.v1.SignalHouseholdWorkflowRequest;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.lending.v1.LintLoansRequest;
import com.acme.lending.v1.Loan;
import com.acme.lending.v1.LoanValidationServiceGrpc;
import java.util.List;

/** Reads acme.customers.v1.HouseholdWorkflowService/SignalHouseholdWorkflow and hands what it keeps to the destination of its kind. */
final class ForwardHouseholdWorkflowId {
    private ForwardHouseholdWorkflowId() {}

    /** What the job keeps of each SignalHouseholdWorkflow response. */
    record Extract(String referenceId, String householdId, String message, String correlationId) {}

    /** Where the job hands each snapshot. */
    interface Destination {
        void push(Extract snapshot);
    }

    /** Sends snapshots to acme.compliance.v1.ComplianceCaseWorkflowService. */
    static final class ComplianceCaseWorkflowDestination implements Destination {
        private final ComplianceCaseWorkflowServiceGrpc.ComplianceCaseWorkflowServiceBlockingStub stub;

        ComplianceCaseWorkflowDestination(ChannelRegistry channels) {
            this.stub = ComplianceCaseWorkflowServiceGrpc.newBlockingStub(channels.lookup("acme.compliance.v1.ComplianceCaseWorkflowService"));
        }

        @Override
        public void push(Extract snapshot) {
            stub.listComplianceCaseWorkflows(ListComplianceCaseWorkflowsRequest.newBuilder()
                    .setFilter(ListComplianceCaseWorkflowsRequest.Filter.newBuilder().setQuery(snapshot.message()))
                    .build());
        }
    }

    /** Sends snapshots to acme.compliance.v1.ControlQueryService. */
    static final class ControlQueryDestination implements Destination {
        private final ControlQueryServiceGrpc.ControlQueryServiceBlockingStub stub;

        ControlQueryDestination(ChannelRegistry channels) {
            this.stub = ControlQueryServiceGrpc.newBlockingStub(channels.lookup("acme.compliance.v1.ControlQueryService"));
        }

        @Override
        public void push(Extract snapshot) {
            stub.countControls(CountControlsRequest.newBuilder()
                    .setFilter(CountControlsRequest.Filter.newBuilder().setOwnerId(snapshot.message()))
                    .build());
        }
    }

    /** Hands snapshots to acme.lending.v1.LoanValidationService. */
    static final class LoanValidationDestination implements Destination {
        private final LoanValidationServiceGrpc.LoanValidationServiceBlockingStub stub;

        LoanValidationDestination(ChannelRegistry channels) {
            this.stub = LoanValidationServiceGrpc.newBlockingStub(channels.lookup("acme.lending.v1.LoanValidationService"));
        }

        @Override
        public void push(Extract snapshot) {
            stub.lintLoans(LintLoansRequest.newBuilder()
                    .setLoan(Loan.newBuilder().setCurrencyCode(snapshot.message()))
                    .setLoanId(snapshot.correlationId())
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var upstream = HouseholdWorkflowServiceGrpc.newBlockingStub(channels.lookup("acme.customers.v1.HouseholdWorkflowService"));
        var found = upstream.signalHouseholdWorkflow(SignalHouseholdWorkflowRequest.newBuilder().setHouseholdId("main-forward-household-workflow-id").build());
        Extract snapshot = new Extract(
                found.getOutcome().getReferenceId(),
                found.getHousehold().getHouseholdId(),
                Text.normalize(found.getResult().getMessage()),
                found.getResult().getCorrelationId());
        List<Destination> chain = List.of(
                new ComplianceCaseWorkflowDestination(channels),
                new ControlQueryDestination(channels),
                new LoanValidationDestination(channels));
        chain.get(0).push(snapshot);
    }
}
