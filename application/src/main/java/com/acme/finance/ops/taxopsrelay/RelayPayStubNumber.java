package com.acme.finance.ops.taxopsrelay;

import com.acme.billing.v1.EstimatePaymentTermRequest;
import com.acme.billing.v1.PaymentTerm;
import com.acme.billing.v1.PaymentTermCalculationServiceGrpc;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.payroll.v1.PayStubLifecycleServiceGrpc;
import com.acme.payroll.v1.TerminatePayStubRequest;
import com.acme.procurement.v1.LintPurchaseRequisitionsRequest;
import com.acme.procurement.v1.PurchaseRequisition;
import com.acme.procurement.v1.PurchaseRequisitionValidationServiceGrpc;

/** Reads acme.payroll.v1.PayStubLifecycleService/TerminatePayStub and hands what it keeps to the target of its kind. */
final class RelayPayStubNumber {
    private RelayPayStubNumber() {}

    /** What the job keeps of each TerminatePayStub response. */
    record Fields(String number, String payStubId, String referenceId, String status) {}

    /** Hands each item on, after noting it. */
    abstract static class Target {
        final void apply(Fields item) {
            System.out.println("handing off " + item.number());
            perform(item);
        }

        protected abstract void perform(Fields item);
    }

    /** Hands items to acme.procurement.v1.PurchaseRequisitionValidationService. */
    static final class PurchaseRequisitionValidationTarget extends Target {
        private final PurchaseRequisitionValidationServiceGrpc.PurchaseRequisitionValidationServiceBlockingStub stub;

        PurchaseRequisitionValidationTarget(ChannelRegistry channels) {
            this.stub = PurchaseRequisitionValidationServiceGrpc.newBlockingStub(channels.lookup("acme.procurement.v1.PurchaseRequisitionValidationService"));
        }

        @Override
        protected void perform(Fields item) {
            stub.lintPurchaseRequisitions(LintPurchaseRequisitionsRequest.newBuilder()
                    .setPurchaseRequisition(PurchaseRequisition.newBuilder().setNotes(item.number()))
                    .build());
        }
    }

    /** Hands items to acme.billing.v1.PaymentTermCalculationService. */
    static final class PaymentTermCalculationTarget extends Target {
        private final PaymentTermCalculationServiceGrpc.PaymentTermCalculationServiceBlockingStub stub;

        PaymentTermCalculationTarget(ChannelRegistry channels) {
            this.stub = PaymentTermCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.billing.v1.PaymentTermCalculationService"));
        }

        @Override
        protected void perform(Fields item) {
            stub.estimatePaymentTerm(EstimatePaymentTermRequest.newBuilder()
                    .setPaymentTerm(PaymentTerm.newBuilder().setDescription(item.payStubId()))
                    .setPaymentTermId(item.status())
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var origin = PayStubLifecycleServiceGrpc.newBlockingStub(channels.lookup("acme.payroll.v1.PayStubLifecycleService"));
        var response = origin.terminatePayStub(TerminatePayStubRequest.newBuilder().setPayStubId("current-relay-pay-stub-number").build());
        Fields item = new Fields(
                response.getPayStub().getNumber(),
                Text.normalize(response.getPayStub().getPayStubId()),
                Text.normalize(response.getOutcome().getReferenceId()),
                Text.normalize(response.getResult().getStatus()));
        Target target = new PaymentTermCalculationTarget(channels);
        target.apply(item);
    }
}
