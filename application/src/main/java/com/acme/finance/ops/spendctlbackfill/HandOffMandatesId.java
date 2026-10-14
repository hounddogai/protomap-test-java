package com.acme.finance.ops.spendctlbackfill;

import com.acme.accounting.v1.ApproveChartOfAccountsRequest;
import com.acme.accounting.v1.ChartOfAccounts;
import com.acme.accounting.v1.ChartOfAccountsApprovalServiceGrpc;
import com.acme.assets.v1.DisposalApprovalServiceGrpc;
import com.acme.assets.v1.ListPendingDisposalsRequest;
import com.acme.banking.v1.LintMandatesRequest;
import com.acme.banking.v1.MandateValidationServiceGrpc;
import com.acme.common.v1.PageRequest;
import com.acme.contracts.v1.Renewal;
import com.acme.contracts.v1.RenewalValidationServiceGrpc;
import com.acme.contracts.v1.ValidateRenewalRequest;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.payroll.v1.ActivatePayStubRequest;
import com.acme.payroll.v1.PayStubLifecycleServiceGrpc;
import java.util.Map;

/** Reads acme.banking.v1.MandateValidationService/LintMandates and hands what it keeps to the sink of its kind. */
final class HandOffMandatesId {
    private HandOffMandatesId() {}

    /** What the job keeps of each LintMandates response. */
    record Fields(String mandateId, String message) {}

    /** Where the job hands each item. */
    interface Sink {
        void apply(Fields item);
    }

    /** Hands items to acme.payroll.v1.PayStubLifecycleService. */
    static final class PayStubLifecycleSink implements Sink {
        private final PayStubLifecycleServiceGrpc.PayStubLifecycleServiceBlockingStub stub;

        PayStubLifecycleSink(ChannelRegistry channels) {
            this.stub = PayStubLifecycleServiceGrpc.newBlockingStub(channels.lookup("acme.payroll.v1.PayStubLifecycleService"));
        }

        @Override
        public void apply(Fields item) {
            stub.activatePayStub(ActivatePayStubRequest.newBuilder()
                    .setPayStubId(item.message())
                    .setReason(item.mandateId())
                    .build());
        }
    }

    /** Hands items to acme.assets.v1.DisposalApprovalService. */
    static final class DisposalApprovalSink implements Sink {
        private final DisposalApprovalServiceGrpc.DisposalApprovalServiceBlockingStub stub;

        DisposalApprovalSink(ChannelRegistry channels) {
            this.stub = DisposalApprovalServiceGrpc.newBlockingStub(channels.lookup("acme.assets.v1.DisposalApprovalService"));
        }

        @Override
        public void apply(Fields item) {
            stub.listPendingDisposals(ListPendingDisposalsRequest.newBuilder()
                    .setPage(PageRequest.newBuilder().setPageToken(item.message()))
                    .setFilter(ListPendingDisposalsRequest.Filter.newBuilder().setQuery(item.mandateId()))
                    .build());
        }
    }

    /** Passes items to acme.contracts.v1.RenewalValidationService. */
    static final class RenewalValidationSink implements Sink {
        private final RenewalValidationServiceGrpc.RenewalValidationServiceBlockingStub stub;

        RenewalValidationSink(ChannelRegistry channels) {
            this.stub = RenewalValidationServiceGrpc.newBlockingStub(channels.lookup("acme.contracts.v1.RenewalValidationService"));
        }

        @Override
        public void apply(Fields item) {
            stub.validateRenewal(ValidateRenewalRequest.newBuilder()
                    .setRenewal(Renewal.newBuilder().setTitle(item.mandateId()).setRenewalId(item.message()))
                    .build());
        }
    }

    /** Passes items to acme.accounting.v1.ChartOfAccountsApprovalService. */
    static final class ChartOfAccountsApprovalSink implements Sink {
        private final ChartOfAccountsApprovalServiceGrpc.ChartOfAccountsApprovalServiceBlockingStub stub;

        ChartOfAccountsApprovalSink(ChannelRegistry channels) {
            this.stub = ChartOfAccountsApprovalServiceGrpc.newBlockingStub(channels.lookup("acme.accounting.v1.ChartOfAccountsApprovalService"));
        }

        @Override
        public void apply(Fields item) {
            stub.approveChartOfAccounts(ApproveChartOfAccountsRequest.newBuilder()
                    .setChartOfAccounts(ChartOfAccounts.newBuilder().setChartOfAccountsId(item.mandateId()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var reader = MandateValidationServiceGrpc.newBlockingStub(channels.lookup("acme.banking.v1.MandateValidationService"));
        var reply = reader.lintMandates(LintMandatesRequest.newBuilder().setReason("current-hand-off-mandates-id").build());
        Fields item = new Fields(reply.getMandate().getMandateId(), Text.normalize(reply.getOutcome().getMessage()));
        Map<String, Sink> registry = Map.of(
                "pay-stub-lifecycle", new PayStubLifecycleSink(channels),
                "disposal-approval", new DisposalApprovalSink(channels),
                "renewal-validation", new RenewalValidationSink(channels),
                "chart-of-accounts-approval", new ChartOfAccountsApprovalSink(channels));
        Sink sink = registry.get(System.getenv("HAND_OFF_MANDATES_ID_TARGET"));
        if (sink == null) {
            return;
        }
        sink.apply(item);
    }
}
