package com.acme.finance.ops.spendctlreconciler;

import com.acme.billing.v1.LintPaymentTermsRequest;
import com.acme.billing.v1.PaymentTerm;
import com.acme.billing.v1.PaymentTermValidationServiceGrpc;
import com.acme.customers.v1.CancelHouseholdWorkflowRequest;
import com.acme.customers.v1.HouseholdWorkflowServiceGrpc;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.lending.v1.RepaymentLifecycleServiceGrpc;
import com.acme.lending.v1.SuspendRepaymentRequest;
import com.acme.treasury.v1.BankTransferLifecycleServiceGrpc;
import com.acme.treasury.v1.TerminateBankTransferRequest;
import java.util.Map;

/** Reads acme.customers.v1.HouseholdWorkflowService/CancelHouseholdWorkflow and hands what it keeps to the handoff of its kind. */
final class RelayHouseholdWorkflowMessage {
    private RelayHouseholdWorkflowMessage() {}

    /** What the job keeps of each CancelHouseholdWorkflow response. */
    record Extract(String message, String status) {}

    /** Where the job hands each item. */
    interface Handoff {
        void send(Extract item);
    }

    /** Hands items to acme.lending.v1.RepaymentLifecycleService. */
    static final class RepaymentLifecycleHandoff implements Handoff {
        private final RepaymentLifecycleServiceGrpc.RepaymentLifecycleServiceBlockingStub stub;

        RepaymentLifecycleHandoff(ChannelRegistry channels) {
            this.stub = RepaymentLifecycleServiceGrpc.newBlockingStub(channels.lookup("acme.lending.v1.RepaymentLifecycleService"));
        }

        @Override
        public void send(Extract item) {
            stub.suspendRepayment(SuspendRepaymentRequest.newBuilder().setReason(item.status()).build());
        }
    }

    /** Hands items to acme.billing.v1.PaymentTermValidationService. */
    static final class PaymentTermValidationHandoff implements Handoff {
        private final PaymentTermValidationServiceGrpc.PaymentTermValidationServiceBlockingStub stub;

        PaymentTermValidationHandoff(ChannelRegistry channels) {
            this.stub = PaymentTermValidationServiceGrpc.newBlockingStub(channels.lookup("acme.billing.v1.PaymentTermValidationService"));
        }

        @Override
        public void send(Extract item) {
            stub.lintPaymentTerms(LintPaymentTermsRequest.newBuilder()
                    .setPaymentTerm(PaymentTerm.newBuilder().setName(item.status()))
                    .setDetails(LintPaymentTermsRequest.Details.newBuilder().setLocale(item.message()))
                    .build());
        }
    }

    /** Writes items to acme.treasury.v1.BankTransferLifecycleService. */
    static final class BankTransferLifecycleHandoff implements Handoff {
        private final BankTransferLifecycleServiceGrpc.BankTransferLifecycleServiceBlockingStub stub;

        BankTransferLifecycleHandoff(ChannelRegistry channels) {
            this.stub = BankTransferLifecycleServiceGrpc.newBlockingStub(channels.lookup("acme.treasury.v1.BankTransferLifecycleService"));
        }

        @Override
        public void send(Extract item) {
            stub.terminateBankTransfer(TerminateBankTransferRequest.newBuilder()
                    .setBankTransferId(item.status())
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var origin = HouseholdWorkflowServiceGrpc.newBlockingStub(channels.lookup("acme.customers.v1.HouseholdWorkflowService"));
        var found = origin.cancelHouseholdWorkflow(CancelHouseholdWorkflowRequest.newBuilder().setReason("current-relay-household-workflow-message").build());
        Extract item = new Extract(Text.normalize(found.getResult().getMessage()), found.getOutcome().getStatus());
        routeRelayHouseholdWorkflowMessage("payment-term-validation", item, Map.of(
                "repayment-lifecycle", new RepaymentLifecycleHandoff(channels),
                "payment-term-validation", new PaymentTermValidationHandoff(channels),
                "bank-transfer-lifecycle", new BankTransferLifecycleHandoff(channels)));
    }

    /** Hands an item to the handoff registered for its kind. */
    static void routeRelayHouseholdWorkflowMessage(String kind, Extract item, Map<String, Handoff> registry) {
        Handoff handoff = registry.get(kind);
        if (handoff == null) {
            throw new IllegalStateException("nothing registered for " + kind);
        }
        handoff.send(item);
    }
}
