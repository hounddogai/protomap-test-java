package com.acme.finance.ops.regreportmirror;

import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.ledger.v1.LedgerAccountQueryServiceGrpc;
import com.acme.ledger.v1.SuggestLedgerAccountsRequest;
import com.acme.procurement.v1.CalculateGoodsReceiptRequest;
import com.acme.procurement.v1.GoodsReceiptCalculationServiceGrpc;
import com.acme.suppliers.v1.DelegateSupplierContractApprovalRequest;
import com.acme.suppliers.v1.SupplierContractApprovalServiceGrpc;
import com.acme.treasury.v1.BankTransfer;
import com.acme.treasury.v1.BankTransferValidationServiceGrpc;
import com.acme.treasury.v1.NormalizeBankTransferRequest;

/** Reads acme.suppliers.v1.SupplierContractApprovalService/DelegateSupplierContractApproval and hands what it keeps to the writer of its kind. */
final class HandOffSupplierContractApprovalMessage {
    private HandOffSupplierContractApprovalMessage() {}

    /** What the job keeps of each DelegateSupplierContractApproval response. */
    record Row(String message, String status) {}

    /** Hands each row on, after noting it. */
    abstract static class Writer {
        final void deliver(Row row) {
            System.out.println("handing off " + row.message());
            perform(row);
        }

        protected abstract void perform(Row row);
    }

    /** Hands rows to acme.ledger.v1.LedgerAccountQueryService. */
    static final class LedgerAccountQueryWriter extends Writer {
        private final LedgerAccountQueryServiceGrpc.LedgerAccountQueryServiceBlockingStub stub;

        LedgerAccountQueryWriter(ChannelRegistry channels) {
            this.stub = LedgerAccountQueryServiceGrpc.newBlockingStub(channels.lookup("acme.ledger.v1.LedgerAccountQueryService"));
        }

        @Override
        protected void perform(Row row) {
            stub.suggestLedgerAccounts(SuggestLedgerAccountsRequest.newBuilder()
                    .setFilter(SuggestLedgerAccountsRequest.Filter.newBuilder().setQuery(row.status()).setRegion(row.message()))
                    .build());
        }
    }

    /** Sends rows to acme.treasury.v1.BankTransferValidationService. */
    static final class BankTransferValidationWriter extends Writer {
        private final BankTransferValidationServiceGrpc.BankTransferValidationServiceBlockingStub stub;

        BankTransferValidationWriter(ChannelRegistry channels) {
            this.stub = BankTransferValidationServiceGrpc.newBlockingStub(channels.lookup("acme.treasury.v1.BankTransferValidationService"));
        }

        @Override
        protected void perform(Row row) {
            stub.normalizeBankTransfer(NormalizeBankTransferRequest.newBuilder()
                    .setBankTransfer(BankTransfer.newBuilder().setBankTransferId(row.message()))
                    .setReason(row.status())
                    .build());
        }
    }

    /** Sends rows to acme.procurement.v1.GoodsReceiptCalculationService. */
    static final class GoodsReceiptCalculationWriter extends Writer {
        private final GoodsReceiptCalculationServiceGrpc.GoodsReceiptCalculationServiceBlockingStub stub;

        GoodsReceiptCalculationWriter(ChannelRegistry channels) {
            this.stub = GoodsReceiptCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.procurement.v1.GoodsReceiptCalculationService"));
        }

        @Override
        protected void perform(Row row) {
            stub.calculateGoodsReceipt(CalculateGoodsReceiptRequest.newBuilder().setReason(row.message()).build());
        }
    }

    static void run(ChannelRegistry channels) {
        var source = SupplierContractApprovalServiceGrpc.newBlockingStub(channels.lookup("acme.suppliers.v1.SupplierContractApprovalService"));
        var response = source.delegateSupplierContractApproval(DelegateSupplierContractApprovalRequest.newBuilder().setReason("nightly-hand-off-supplier-contract-approval-message").build());
        Row row = new Row(
                Text.normalize(response.getResult().getMessage()),
                Text.normalize(response.getOutcome().getStatus()));
        Writer writer = new LedgerAccountQueryWriter(channels);
        writer.deliver(row);
    }
}
