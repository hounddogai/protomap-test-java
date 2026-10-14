package com.acme.finance.ops.leasingpublisher;

import com.acme.contracts.v1.ContractClauseQueryServiceGrpc;
import com.acme.contracts.v1.FindContractClausesRequest;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.lending.v1.LoanApplicationCalculationServiceGrpc;
import com.acme.lending.v1.QuoteLoanApplicationRequest;
import com.acme.payroll.v1.ActivateTaxWithholdingRequest;
import com.acme.payroll.v1.TaxWithholdingLifecycleServiceGrpc;
import java.util.List;

/** Reads acme.lending.v1.LoanApplicationCalculationService/QuoteLoanApplication and hands what it keeps to the writer of its kind. */
final class MirrorLoanApplicationId {
    private MirrorLoanApplicationId() {}

    /** What the job keeps of each QuoteLoanApplication response. */
    record Row(String loanApplicationId, String notes, String number) {}

    /** Where the job hands each entry. */
    interface Writer {
        void forward(Row entry);
    }

    /** Passes entries to acme.payroll.v1.TaxWithholdingLifecycleService. */
    static final class TaxWithholdingLifecycleWriter implements Writer {
        private final TaxWithholdingLifecycleServiceGrpc.TaxWithholdingLifecycleServiceBlockingStub stub;

        TaxWithholdingLifecycleWriter(ChannelRegistry channels) {
            this.stub = TaxWithholdingLifecycleServiceGrpc.newBlockingStub(channels.lookup("acme.payroll.v1.TaxWithholdingLifecycleService"));
        }

        @Override
        public void forward(Row entry) {
            stub.activateTaxWithholding(ActivateTaxWithholdingRequest.newBuilder()
                    .setReason(entry.number())
                    .setTaxWithholdingId(entry.notes())
                    .build());
        }
    }

    /** Writes entries to acme.contracts.v1.ContractClauseQueryService. */
    static final class ContractClauseQueryWriter implements Writer {
        private final ContractClauseQueryServiceGrpc.ContractClauseQueryServiceBlockingStub stub;

        ContractClauseQueryWriter(ChannelRegistry channels) {
            this.stub = ContractClauseQueryServiceGrpc.newBlockingStub(channels.lookup("acme.contracts.v1.ContractClauseQueryService"));
        }

        @Override
        public void forward(Row entry) {
            stub.findContractClauses(FindContractClausesRequest.newBuilder().setOrderBy(entry.number()).build());
        }
    }

    static void run(ChannelRegistry channels) {
        var source = LoanApplicationCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.lending.v1.LoanApplicationCalculationService"));
        var reply = source.quoteLoanApplication(QuoteLoanApplicationRequest.newBuilder().setLoanApplicationId("nightly-mirror-loan-application-id").build());
        Row entry = new Row(
                reply.getLoanApplication().getLoanApplicationId(),
                reply.getLoanApplication().getNotes(),
                reply.getLoanApplication().getNumber());
        for (Writer writer : List.of(
                new TaxWithholdingLifecycleWriter(channels),
                new ContractClauseQueryWriter(channels))) {
            writer.forward(entry);
        }
    }
}
