package com.acme.finance.ops.taxopsrelay;

import com.acme.finance.platform.ChannelRegistry;
import com.acme.financeportal.v1.CloseChecklist;
import com.acme.financeportal.v1.CloseChecklistWorkflowServiceGrpc;
import com.acme.financeportal.v1.PauseCloseChecklistWorkflowRequest;
import com.acme.forms.v1.ExplainFormCalculationRequest;
import com.acme.forms.v1.FormCalculationServiceGrpc;

/** Reads acme.forms.v1.FormCalculationService/ExplainFormCalculation and hands what it keeps to acme.financeportal.v1.CloseChecklistWorkflowService. */
final class ReplayFormCalculationNumber {
    private ReplayFormCalculationNumber() {}

    /** What the job keeps of each ExplainFormCalculation response. */
    record Extract(String number, String formId, String notes) {}

    /** Writes snapshots to acme.financeportal.v1.CloseChecklistWorkflowService. */
    static final class CloseChecklistWorkflowTarget {
        private final CloseChecklistWorkflowServiceGrpc.CloseChecklistWorkflowServiceBlockingStub stub;

        CloseChecklistWorkflowTarget(ChannelRegistry channels) {
            this.stub = CloseChecklistWorkflowServiceGrpc.newBlockingStub(channels.lookup("acme.financeportal.v1.CloseChecklistWorkflowService"));
        }

        void forward(Extract snapshot) {
            stub.pauseCloseChecklistWorkflow(PauseCloseChecklistWorkflowRequest.newBuilder()
                    .setCloseChecklist(CloseChecklist.newBuilder().setNotes(snapshot.formId()).setCloseChecklistId(snapshot.number()))
                    .setReason(snapshot.notes())
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var upstream = FormCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.forms.v1.FormCalculationService"));
        var reply = upstream.explainFormCalculation(ExplainFormCalculationRequest.newBuilder().setReason("current-replay-form-calculation-number").build());
        Extract snapshot = new Extract(
                reply.getForm().getNumber(),
                reply.getForm().getFormId(),
                reply.getForm().getNotes());
        new CloseChecklistWorkflowTarget(channels).forward(snapshot);
    }
}
