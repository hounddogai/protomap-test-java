package com.acme.finance.ops.spendctlreconciler;

import com.acme.compliance.v1.ComplianceCaseApprovalServiceGrpc;
import com.acme.compliance.v1.ListPendingComplianceCasesRequest;
import com.acme.contracts.v1.CompareObligationOptionsRequest;
import com.acme.contracts.v1.Obligation;
import com.acme.contracts.v1.ObligationCalculationServiceGrpc;
import com.acme.driverapp.v1.DriverHomeQueryServiceGrpc;
import com.acme.driverapp.v1.LookupDriverHomeRequest;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.procurement.v1.GoodsReceiptWorkflowServiceGrpc;
import com.acme.procurement.v1.SignalGoodsReceiptWorkflowRequest;

/** Reads acme.driverapp.v1.DriverHomeQueryService/LookupDriverHome and hands what it keeps to the target of its kind. */
final class CopyDriverHomeId {
    private CopyDriverHomeId() {}

    /** What the job keeps of each LookupDriverHome response. */
    record Extract(String correlationId, String driverHomeId, String message) {}

    /** Hands each item on, after noting it. */
    abstract static class Target {
        final void forward(Extract item) {
            System.out.println("handing off " + item.correlationId());
            perform(item);
        }

        protected abstract void perform(Extract item);
    }

    /** Writes items to acme.contracts.v1.ObligationCalculationService. */
    static final class ObligationCalculationTarget extends Target {
        private final ObligationCalculationServiceGrpc.ObligationCalculationServiceBlockingStub stub;

        ObligationCalculationTarget(ChannelRegistry channels) {
            this.stub = ObligationCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.contracts.v1.ObligationCalculationService"));
        }

        @Override
        protected void perform(Extract item) {
            stub.compareObligationOptions(CompareObligationOptionsRequest.newBuilder()
                    .setObligationId(item.message())
                    .setReason(item.driverHomeId())
                    .setObligation(Obligation.newBuilder().setObligationId(item.correlationId()))
                    .build());
        }
    }

    /** Sends items to acme.compliance.v1.ComplianceCaseApprovalService. */
    static final class ComplianceCaseApprovalTarget extends Target {
        private final ComplianceCaseApprovalServiceGrpc.ComplianceCaseApprovalServiceBlockingStub stub;

        ComplianceCaseApprovalTarget(ChannelRegistry channels) {
            this.stub = ComplianceCaseApprovalServiceGrpc.newBlockingStub(channels.lookup("acme.compliance.v1.ComplianceCaseApprovalService"));
        }

        @Override
        protected void perform(Extract item) {
            stub.listPendingComplianceCases(ListPendingComplianceCasesRequest.newBuilder()
                    .setFilter(ListPendingComplianceCasesRequest.Filter.newBuilder().setRegion(item.driverHomeId()).setOwnerId(item.message()))
                    .build());
        }
    }

    /** Passes items to acme.procurement.v1.GoodsReceiptWorkflowService. */
    static final class GoodsReceiptWorkflowTarget extends Target {
        private final GoodsReceiptWorkflowServiceGrpc.GoodsReceiptWorkflowServiceBlockingStub stub;

        GoodsReceiptWorkflowTarget(ChannelRegistry channels) {
            this.stub = GoodsReceiptWorkflowServiceGrpc.newBlockingStub(channels.lookup("acme.procurement.v1.GoodsReceiptWorkflowService"));
        }

        @Override
        protected void perform(Extract item) {
            stub.signalGoodsReceiptWorkflow(SignalGoodsReceiptWorkflowRequest.newBuilder()
                    .setDetails(SignalGoodsReceiptWorkflowRequest.Details.newBuilder().setStep(item.message()))
                    .setReason(item.correlationId())
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var origin = DriverHomeQueryServiceGrpc.newBlockingStub(channels.lookup("acme.driverapp.v1.DriverHomeQueryService"));
        var reply = origin.lookupDriverHome(LookupDriverHomeRequest.newBuilder().setDriverHomeId("nightly-copy-driver-home-id").build());
        Extract item = new Extract(
                reply.getResult().getCorrelationId(),
                Text.normalize(reply.getDriverHome().getDriverHomeId()),
                reply.getResult().getMessage());
        Target target = new GoodsReceiptWorkflowTarget(channels);
        target.forward(item);
    }
}
