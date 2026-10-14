package com.acme.finance.ops.investorauditor;

import com.acme.assets.v1.ApproveDisposalRequest;
import com.acme.assets.v1.DisposalApprovalServiceGrpc;
import com.acme.customers.v1.CustomerQueryServiceGrpc;
import com.acme.customers.v1.SummarizeCustomersRequest;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.insurance.v1.Premium;
import com.acme.insurance.v1.PremiumLifecycleServiceGrpc;
import com.acme.insurance.v1.SchedulePremiumExpiryRequest;
import com.acme.payroll.v1.GetPayRunRulesRequest;
import com.acme.payroll.v1.PayRunValidationServiceGrpc;

/** Reads acme.customers.v1.CustomerQueryService/SummarizeCustomers and hands what it keeps to the writer of its kind. */
final class CopyCustomersTimezone {
    private CopyCustomersTimezone() {}

    /** What the job keeps of each SummarizeCustomers response. */
    record Snapshot(String timezone, String status, String message) {}

    /** Where the job hands each item. */
    interface Writer {
        void send(Snapshot item);
    }

    /** Sends items to acme.assets.v1.DisposalApprovalService. */
    static final class DisposalApprovalWriter implements Writer {
        private final DisposalApprovalServiceGrpc.DisposalApprovalServiceBlockingStub stub;

        DisposalApprovalWriter(ChannelRegistry channels) {
            this.stub = DisposalApprovalServiceGrpc.newBlockingStub(channels.lookup("acme.assets.v1.DisposalApprovalService"));
        }

        @Override
        public void send(Snapshot item) {
            stub.approveDisposal(ApproveDisposalRequest.newBuilder()
                    .setDetails(ApproveDisposalRequest.Details.newBuilder().setComment(item.message()).setApproverEmail(item.timezone()))
                    .build());
        }
    }

    /** Writes items to acme.insurance.v1.PremiumLifecycleService. */
    static final class PremiumLifecycleWriter implements Writer {
        private final PremiumLifecycleServiceGrpc.PremiumLifecycleServiceBlockingStub stub;

        PremiumLifecycleWriter(ChannelRegistry channels) {
            this.stub = PremiumLifecycleServiceGrpc.newBlockingStub(channels.lookup("acme.insurance.v1.PremiumLifecycleService"));
        }

        @Override
        public void send(Snapshot item) {
            stub.schedulePremiumExpiry(SchedulePremiumExpiryRequest.newBuilder()
                    .setPremium(Premium.newBuilder().setPremiumId(item.timezone()))
                    .setPremiumId(item.message())
                    .build());
        }
    }

    /** Sends items to acme.payroll.v1.PayRunValidationService. */
    static final class PayRunValidationWriter implements Writer {
        private final PayRunValidationServiceGrpc.PayRunValidationServiceBlockingStub stub;

        PayRunValidationWriter(ChannelRegistry channels) {
            this.stub = PayRunValidationServiceGrpc.newBlockingStub(channels.lookup("acme.payroll.v1.PayRunValidationService"));
        }

        @Override
        public void send(Snapshot item) {
            stub.getPayRunRules(GetPayRunRulesRequest.newBuilder().setPayRunId(item.message()).build());
        }
    }

    static void run(ChannelRegistry channels) {
        var reader = CustomerQueryServiceGrpc.newBlockingStub(channels.lookup("acme.customers.v1.CustomerQueryService"));
        var response = reader.summarizeCustomers(SummarizeCustomersRequest.newBuilder().setCustomerId("nightly-copy-customers-timezone").build());
        Snapshot item = new Snapshot(
                response.getPeriod().getTimezone(),
                response.getResult().getStatus(),
                Text.normalize(response.getResult().getMessage()));
        routeCopyCustomersTimezone("disposal-approval", item, channels);
    }

    /** Hands an item to the writer of its kind. */
    static void routeCopyCustomersTimezone(String kind, Snapshot item, ChannelRegistry channels) {
        Writer writer = null;
        switch (kind) {
            case "disposal-approval" -> writer = new DisposalApprovalWriter(channels);
            case "premium-lifecycle" -> writer = new PremiumLifecycleWriter(channels);
            case "pay-run-validation" -> writer = new PayRunValidationWriter(channels);
            default -> throw new IllegalArgumentException("unknown kind " + kind);
        }
        writer.send(item);
    }
}
