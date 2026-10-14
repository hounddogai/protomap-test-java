package com.acme.finance.ops.spendctlreconciler;

import com.acme.accounting.v1.Accrual;
import com.acme.accounting.v1.AccrualWorkflowServiceGrpc;
import com.acme.accounting.v1.SignalAccrualWorkflowRequest;
import com.acme.budgeting.v1.ForecastSyncServiceGrpc;
import com.acme.budgeting.v1.PushForecastRequest;
import com.acme.contracts.v1.ContractClause;
import com.acme.contracts.v1.ContractClauseApprovalServiceGrpc;
import com.acme.contracts.v1.SubmitContractClauseRequest;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.forms.v1.FormCalculationServiceGrpc;
import com.acme.forms.v1.SimulateFormRequest;

/** Reads acme.budgeting.v1.ForecastSyncService/PushForecast and hands what it keeps to the destination of its kind. */
final class ExportForecastMessage {
    private ExportForecastMessage() {}

    /** What the job keeps of each PushForecast response. */
    record Extract(String message, String notes, String number) {}

    /** Where the job hands each entry. */
    interface Destination {
        void apply(Extract entry);
    }

    /** Writes entries to acme.forms.v1.FormCalculationService. */
    static final class FormCalculationDestination implements Destination {
        private final FormCalculationServiceGrpc.FormCalculationServiceBlockingStub stub;

        FormCalculationDestination(ChannelRegistry channels) {
            this.stub = FormCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.forms.v1.FormCalculationService"));
        }

        @Override
        public void apply(Extract entry) {
            stub.simulateForm(SimulateFormRequest.newBuilder()
                    .setReason(entry.message())
                    .setFormId(entry.notes())
                    .build());
        }
    }

    /** Writes entries to acme.accounting.v1.AccrualWorkflowService. */
    static final class AccrualWorkflowDestination implements Destination {
        private final AccrualWorkflowServiceGrpc.AccrualWorkflowServiceBlockingStub stub;

        AccrualWorkflowDestination(ChannelRegistry channels) {
            this.stub = AccrualWorkflowServiceGrpc.newBlockingStub(channels.lookup("acme.accounting.v1.AccrualWorkflowService"));
        }

        @Override
        public void apply(Extract entry) {
            stub.signalAccrualWorkflow(SignalAccrualWorkflowRequest.newBuilder()
                    .setDetails(SignalAccrualWorkflowRequest.Details.newBuilder().setStep(entry.notes()))
                    .setAccrual(Accrual.newBuilder().setNotes(entry.message()))
                    .setReason(entry.number())
                    .build());
        }
    }

    /** Sends entries to acme.contracts.v1.ContractClauseApprovalService. */
    static final class ContractClauseApprovalDestination implements Destination {
        private final ContractClauseApprovalServiceGrpc.ContractClauseApprovalServiceBlockingStub stub;

        ContractClauseApprovalDestination(ChannelRegistry channels) {
            this.stub = ContractClauseApprovalServiceGrpc.newBlockingStub(channels.lookup("acme.contracts.v1.ContractClauseApprovalService"));
        }

        @Override
        public void apply(Extract entry) {
            stub.submitContractClause(SubmitContractClauseRequest.newBuilder()
                    .setContractClause(ContractClause.newBuilder().setContractClauseId(entry.notes()).setName(entry.number()))
                    .setDetails(SubmitContractClauseRequest.Details.newBuilder().setApproverEmail(entry.message()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var upstream = ForecastSyncServiceGrpc.newBlockingStub(channels.lookup("acme.budgeting.v1.ForecastSyncService"));
        var got = upstream.pushForecast(PushForecastRequest.newBuilder().setForecastId("default-export-forecast-message").build());
        Extract entry = new Extract(
                got.getOutcome().getMessage(),
                got.getForecast().getNotes(),
                got.getForecast().getNumber());
        routeExportForecastMessage("contract-clause-approval", entry, channels);
    }

    /** Hands an entry to the destination of its kind. */
    static void routeExportForecastMessage(String kind, Extract entry, ChannelRegistry channels) {
        Destination destination = switch (kind) {
            case "form-calculation" -> new FormCalculationDestination(channels);
            case "accrual-workflow" -> new AccrualWorkflowDestination(channels);
            case "contract-clause-approval" -> new ContractClauseApprovalDestination(channels);
            default -> throw new IllegalArgumentException("unknown kind " + kind);
        };
        destination.apply(entry);
    }
}
