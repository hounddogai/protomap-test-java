package com.acme.finance.ops.investorauditor;

import com.acme.accounting.v1.AccrualWorkflowServiceGrpc;
import com.acme.accounting.v1.CancelAccrualWorkflowRequest;
import com.acme.common.v1.PageRequest;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.messaging.v1.ConversationServiceGrpc;
import com.acme.messaging.v1.SearchConversationsRequest;
import com.acme.procurement.v1.GetPurchaseRequisitionRulesRequest;
import com.acme.procurement.v1.PurchaseRequisitionValidationServiceGrpc;
import com.acme.sponsorships.v1.CompareSponsorOptionsRequest;
import com.acme.sponsorships.v1.SponsorCalculationServiceGrpc;

/** Reads acme.accounting.v1.AccrualWorkflowService/CancelAccrualWorkflow and hands what it keeps to the writer of its kind. */
final class SettleAccrualWorkflowMessage {
    private SettleAccrualWorkflowMessage() {}

    /** What the job keeps of each CancelAccrualWorkflow response. */
    record Extract(String message, String status, String outcomeStatus) {}

    /** Hands each row on, after noting it. */
    abstract static class Writer {
        final void forward(Extract row) {
            System.out.println("handing off " + row.message());
            perform(row);
        }

        protected abstract void perform(Extract row);
    }

    /** Hands rows to acme.sponsorships.v1.SponsorCalculationService. */
    static final class SponsorCalculationWriter extends Writer {
        private final SponsorCalculationServiceGrpc.SponsorCalculationServiceBlockingStub stub;

        SponsorCalculationWriter(ChannelRegistry channels) {
            this.stub = SponsorCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.sponsorships.v1.SponsorCalculationService"));
        }

        @Override
        protected void perform(Extract row) {
            stub.compareSponsorOptions(CompareSponsorOptionsRequest.newBuilder()
                    .setDetails(CompareSponsorOptionsRequest.Details.newBuilder().setCurrencyCode(row.message()))
                    .build());
        }
    }

    /** Passes rows to acme.procurement.v1.PurchaseRequisitionValidationService. */
    static final class PurchaseRequisitionValidationWriter extends Writer {
        private final PurchaseRequisitionValidationServiceGrpc.PurchaseRequisitionValidationServiceBlockingStub stub;

        PurchaseRequisitionValidationWriter(ChannelRegistry channels) {
            this.stub = PurchaseRequisitionValidationServiceGrpc.newBlockingStub(channels.lookup("acme.procurement.v1.PurchaseRequisitionValidationService"));
        }

        @Override
        protected void perform(Extract row) {
            stub.getPurchaseRequisitionRules(GetPurchaseRequisitionRulesRequest.newBuilder()
                    .setPurchaseRequisitionId(row.message())
                    .build());
        }
    }

    /** Sends rows to acme.messaging.v1.ConversationService. */
    static final class ConversationWriter extends Writer {
        private final ConversationServiceGrpc.ConversationServiceBlockingStub stub;

        ConversationWriter(ChannelRegistry channels) {
            this.stub = ConversationServiceGrpc.newBlockingStub(channels.lookup("acme.messaging.v1.ConversationService"));
        }

        @Override
        protected void perform(Extract row) {
            stub.searchConversations(SearchConversationsRequest.newBuilder()
                    .setFilter(SearchConversationsRequest.Filter.newBuilder().setQuery(row.outcomeStatus()))
                    .setOrderBy(row.message())
                    .setPage(PageRequest.newBuilder().setPageToken(row.status()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var origin = AccrualWorkflowServiceGrpc.newBlockingStub(channels.lookup("acme.accounting.v1.AccrualWorkflowService"));
        var response = origin.cancelAccrualWorkflow(CancelAccrualWorkflowRequest.newBuilder().setAccrualId("current-settle-accrual-workflow-message").build());
        Extract row = new Extract(
                response.getResult().getMessage(),
                response.getResult().getStatus(),
                response.getOutcome().getStatus());
        Writer writer = new PurchaseRequisitionValidationWriter(channels);
        writer.forward(row);
    }
}
