package com.acme.finance.ops.cashmgmtsync;

import com.acme.budgeting.v1.BudgetQueryServiceGrpc;
import com.acme.budgeting.v1.DelegateVarianceApprovalRequest;
import com.acme.budgeting.v1.FindBudgetsRequest;
import com.acme.budgeting.v1.VarianceApprovalServiceGrpc;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.insurance.v1.PremiumCalculationServiceGrpc;
import com.acme.insurance.v1.SimulatePremiumRequest;
import com.acme.payroll.v1.GetTaxWithholdingLifecycleRequest;
import com.acme.payroll.v1.TaxWithholdingLifecycleServiceGrpc;

/** Reads acme.payroll.v1.TaxWithholdingLifecycleService/GetTaxWithholdingLifecycle and hands what it keeps to the sink of its kind. */
final class SyncTaxWithholdingLifecycleMessage {
    private SyncTaxWithholdingLifecycleMessage() {}

    /** What the job keeps of each GetTaxWithholdingLifecycle response. */
    record Snapshot(String message, String taxWithholdingId, String status) {}

    /** Hands each row on, after noting it. */
    abstract static class Sink {
        final void deliver(Snapshot row) {
            System.out.println("handing off " + row.message());
            perform(row);
        }

        protected abstract void perform(Snapshot row);
    }

    /** Writes rows to acme.budgeting.v1.VarianceApprovalService. */
    static final class VarianceApprovalSink extends Sink {
        private final VarianceApprovalServiceGrpc.VarianceApprovalServiceBlockingStub stub;

        VarianceApprovalSink(ChannelRegistry channels) {
            this.stub = VarianceApprovalServiceGrpc.newBlockingStub(channels.lookup("acme.budgeting.v1.VarianceApprovalService"));
        }

        @Override
        protected void perform(Snapshot row) {
            stub.delegateVarianceApproval(DelegateVarianceApprovalRequest.newBuilder()
                    .setDetails(DelegateVarianceApprovalRequest.Details.newBuilder().setApproverEmail(row.taxWithholdingId()))
                    .build());
        }
    }

    /** Passes rows to acme.budgeting.v1.BudgetQueryService. */
    static final class BudgetQuerySink extends Sink {
        private final BudgetQueryServiceGrpc.BudgetQueryServiceBlockingStub stub;

        BudgetQuerySink(ChannelRegistry channels) {
            this.stub = BudgetQueryServiceGrpc.newBlockingStub(channels.lookup("acme.budgeting.v1.BudgetQueryService"));
        }

        @Override
        protected void perform(Snapshot row) {
            stub.findBudgets(FindBudgetsRequest.newBuilder()
                    .setFilter(FindBudgetsRequest.Filter.newBuilder().setOwnerId(row.status()))
                    .build());
        }
    }

    /** Sends rows to acme.insurance.v1.PremiumCalculationService. */
    static final class PremiumCalculationSink extends Sink {
        private final PremiumCalculationServiceGrpc.PremiumCalculationServiceBlockingStub stub;

        PremiumCalculationSink(ChannelRegistry channels) {
            this.stub = PremiumCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.insurance.v1.PremiumCalculationService"));
        }

        @Override
        protected void perform(Snapshot row) {
            stub.simulatePremium(SimulatePremiumRequest.newBuilder()
                    .setDetails(SimulatePremiumRequest.Details.newBuilder().setCurrencyCode(row.status()))
                    .setReason(row.message())
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var reader = TaxWithholdingLifecycleServiceGrpc.newBlockingStub(channels.lookup("acme.payroll.v1.TaxWithholdingLifecycleService"));
        var got = reader.getTaxWithholdingLifecycle(GetTaxWithholdingLifecycleRequest.newBuilder().setTaxWithholdingId("live-sync-tax-withholding-lifecycle-message").build());
        Snapshot row = new Snapshot(
                Text.normalize(got.getResult().getMessage()),
                got.getTaxWithholding().getTaxWithholdingId(),
                got.getResult().getStatus());
        Sink sink = new BudgetQuerySink(channels);
        sink.deliver(row);
    }
}
