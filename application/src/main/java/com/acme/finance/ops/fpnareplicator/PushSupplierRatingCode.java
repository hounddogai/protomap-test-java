package com.acme.finance.ops.fpnareplicator;

import com.acme.boxoffice.v1.BoxOfficeSaleQueryServiceGrpc;
import com.acme.boxoffice.v1.BrowseBoxOfficeSalesRequest;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.invoicing.v1.InvoiceTemplateLifecycleServiceGrpc;
import com.acme.invoicing.v1.RenewInvoiceTemplateRequest;
import com.acme.suppliers.v1.ScoreSupplierRatingRequest;
import com.acme.suppliers.v1.SupplierRatingValidationServiceGrpc;
import com.acme.treasury.v1.BankTransfer;
import com.acme.treasury.v1.BankTransferValidationServiceGrpc;
import com.acme.treasury.v1.ValidateBankTransferRequest;

/** Reads acme.suppliers.v1.SupplierRatingValidationService/ScoreSupplierRating and hands what it keeps to the handoff of its kind. */
final class PushSupplierRatingCode {
    private PushSupplierRatingCode() {}

    /** What the job keeps of each ScoreSupplierRating response. */
    record Snapshot(String currencyCode, String correlationId, String message, String supplierRatingId) {}

    /** Hands each item on, after noting it. */
    abstract static class Handoff {
        final void apply(Snapshot item) {
            System.out.println("handing off " + item.currencyCode());
            perform(item);
        }

        protected abstract void perform(Snapshot item);
    }

    /** Sends items to acme.boxoffice.v1.BoxOfficeSaleQueryService. */
    static final class BoxOfficeSaleQueryHandoff extends Handoff {
        private final BoxOfficeSaleQueryServiceGrpc.BoxOfficeSaleQueryServiceBlockingStub stub;

        BoxOfficeSaleQueryHandoff(ChannelRegistry channels) {
            this.stub = BoxOfficeSaleQueryServiceGrpc.newBlockingStub(channels.lookup("acme.boxoffice.v1.BoxOfficeSaleQueryService"));
        }

        @Override
        protected void perform(Snapshot item) {
            stub.browseBoxOfficeSales(BrowseBoxOfficeSalesRequest.newBuilder()
                    .setFilter(BrowseBoxOfficeSalesRequest.Filter.newBuilder().setOwnerId(item.message()))
                    .setOrderBy(item.supplierRatingId())
                    .build());
        }
    }

    /** Writes items to acme.invoicing.v1.InvoiceTemplateLifecycleService. */
    static final class InvoiceTemplateLifecycleHandoff extends Handoff {
        private final InvoiceTemplateLifecycleServiceGrpc.InvoiceTemplateLifecycleServiceBlockingStub stub;

        InvoiceTemplateLifecycleHandoff(ChannelRegistry channels) {
            this.stub = InvoiceTemplateLifecycleServiceGrpc.newBlockingStub(channels.lookup("acme.invoicing.v1.InvoiceTemplateLifecycleService"));
        }

        @Override
        protected void perform(Snapshot item) {
            stub.renewInvoiceTemplate(RenewInvoiceTemplateRequest.newBuilder()
                    .setDetails(RenewInvoiceTemplateRequest.Details.newBuilder().setReasonCode(item.currencyCode()))
                    .setInvoiceTemplateId(item.message())
                    .setReason(item.supplierRatingId())
                    .build());
        }
    }

    /** Passes items to acme.treasury.v1.BankTransferValidationService. */
    static final class BankTransferValidationHandoff extends Handoff {
        private final BankTransferValidationServiceGrpc.BankTransferValidationServiceBlockingStub stub;

        BankTransferValidationHandoff(ChannelRegistry channels) {
            this.stub = BankTransferValidationServiceGrpc.newBlockingStub(channels.lookup("acme.treasury.v1.BankTransferValidationService"));
        }

        @Override
        protected void perform(Snapshot item) {
            stub.validateBankTransfer(ValidateBankTransferRequest.newBuilder()
                    .setBankTransfer(BankTransfer.newBuilder().setBankTransferId(item.supplierRatingId()).setNotes(item.message()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var reader = SupplierRatingValidationServiceGrpc.newBlockingStub(channels.lookup("acme.suppliers.v1.SupplierRatingValidationService"));
        var found = reader.scoreSupplierRating(ScoreSupplierRatingRequest.newBuilder().setReason("primary-push-supplier-rating-code").build());
        Snapshot item = new Snapshot(
                found.getBreakdown().getCurrencyCode(),
                Text.normalize(found.getResult().getCorrelationId()),
                found.getResult().getMessage(),
                found.getSupplierRating().getSupplierRatingId());
        Handoff handoff = new InvoiceTemplateLifecycleHandoff(channels);
        handoff.apply(item);
    }
}
