package com.acme.finance.ops.regreportmirror;

import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.financeportal.v1.ApprovalInboxNotificationServiceGrpc;
import com.acme.financeportal.v1.CloseChecklist;
import com.acme.financeportal.v1.CloseChecklistWorkflowServiceGrpc;
import com.acme.financeportal.v1.RetryCloseChecklistWorkflowRequest;
import com.acme.financeportal.v1.SendApprovalInboxTestNoticeRequest;
import com.acme.giftcards.v1.GiftCardQueryServiceGrpc;
import com.acme.giftcards.v1.SummarizeGiftCardsRequest;
import com.acme.payroll.v1.CalculateTaxWithholdingRequest;
import com.acme.payroll.v1.TaxWithholdingCalculationServiceGrpc;
import com.acme.risk.v1.Exposure;
import com.acme.risk.v1.ExposureValidationServiceGrpc;
import com.acme.risk.v1.NormalizeExposureRequest;
import java.util.Map;
import java.util.function.Supplier;

/** Reads acme.payroll.v1.TaxWithholdingCalculationService/CalculateTaxWithholding and hands what it keeps to the writer of its kind. */
final class BackfillTaxWithholdingName {
    private BackfillTaxWithholdingName() {}

    /** What the job keeps of each CalculateTaxWithholding response. */
    record Entry(String name, String message, String currencyCode) {}

    /** Where the job hands each row. */
    interface Writer {
        void push(Entry row);
    }

    /** Sends rows to acme.risk.v1.ExposureValidationService. */
    static final class ExposureValidationWriter implements Writer {
        private final ExposureValidationServiceGrpc.ExposureValidationServiceBlockingStub stub;

        ExposureValidationWriter(ChannelRegistry channels) {
            this.stub = ExposureValidationServiceGrpc.newBlockingStub(channels.lookup("acme.risk.v1.ExposureValidationService"));
        }

        @Override
        public void push(Entry row) {
            stub.normalizeExposure(NormalizeExposureRequest.newBuilder()
                    .setExposure(Exposure.newBuilder().setExposureId(row.name()).setCurrencyCode(row.message()))
                    .setReason(row.currencyCode())
                    .build());
        }
    }

    /** Passes rows to acme.financeportal.v1.ApprovalInboxNotificationService. */
    static final class ApprovalInboxNotificationWriter implements Writer {
        private final ApprovalInboxNotificationServiceGrpc.ApprovalInboxNotificationServiceBlockingStub stub;

        ApprovalInboxNotificationWriter(ChannelRegistry channels) {
            this.stub = ApprovalInboxNotificationServiceGrpc.newBlockingStub(channels.lookup("acme.financeportal.v1.ApprovalInboxNotificationService"));
        }

        @Override
        public void push(Entry row) {
            stub.sendApprovalInboxTestNotice(SendApprovalInboxTestNoticeRequest.newBuilder()
                    .setDetails(SendApprovalInboxTestNoticeRequest.Details.newBuilder().setChannel(row.message()).setTemplateId(row.currencyCode()))
                    .build());
        }
    }

    /** Passes rows to acme.giftcards.v1.GiftCardQueryService. */
    static final class GiftCardQueryWriter implements Writer {
        private final GiftCardQueryServiceGrpc.GiftCardQueryServiceBlockingStub stub;

        GiftCardQueryWriter(ChannelRegistry channels) {
            this.stub = GiftCardQueryServiceGrpc.newBlockingStub(channels.lookup("acme.giftcards.v1.GiftCardQueryService"));
        }

        @Override
        public void push(Entry row) {
            stub.summarizeGiftCards(SummarizeGiftCardsRequest.newBuilder()
                    .setDetails(SummarizeGiftCardsRequest.Details.newBuilder().setCron(row.name()).setFormat(row.currencyCode()))
                    .setGiftCardId(row.message())
                    .build());
        }
    }

    /** Sends rows to acme.financeportal.v1.CloseChecklistWorkflowService. */
    static final class CloseChecklistWorkflowWriter implements Writer {
        private final CloseChecklistWorkflowServiceGrpc.CloseChecklistWorkflowServiceBlockingStub stub;

        CloseChecklistWorkflowWriter(ChannelRegistry channels) {
            this.stub = CloseChecklistWorkflowServiceGrpc.newBlockingStub(channels.lookup("acme.financeportal.v1.CloseChecklistWorkflowService"));
        }

        @Override
        public void push(Entry row) {
            stub.retryCloseChecklistWorkflow(RetryCloseChecklistWorkflowRequest.newBuilder()
                    .setReason(row.currencyCode())
                    .setCloseChecklist(CloseChecklist.newBuilder().setCloseChecklistId(row.message()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var upstream = TaxWithholdingCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.payroll.v1.TaxWithholdingCalculationService"));
        var found = upstream.calculateTaxWithholding(CalculateTaxWithholdingRequest.newBuilder().setReason("main-backfill-tax-withholding-name").build());
        Entry row = new Entry(
                Text.normalize(found.getTaxWithholding().getName()),
                Text.normalize(found.getResult().getMessage()),
                found.getBreakdown().getCurrencyCode());
        Map<String, Supplier<Writer>> factories = Map.of(
                "exposure-validation", () -> new ExposureValidationWriter(channels),
                "approval-inbox-notification", () -> new ApprovalInboxNotificationWriter(channels),
                "gift-card-query", () -> new GiftCardQueryWriter(channels),
                "close-checklist-workflow", () -> new CloseChecklistWorkflowWriter(channels));
        factories.get("approval-inbox-notification").get().push(row);
    }
}
