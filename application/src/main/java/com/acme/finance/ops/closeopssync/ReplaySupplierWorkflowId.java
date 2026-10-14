package com.acme.finance.ops.closeopssync;

import com.acme.finance.platform.ChannelRegistry;
import com.acme.insurance.v1.Claim;
import com.acme.insurance.v1.ClaimApprovalServiceGrpc;
import com.acme.insurance.v1.DelegateClaimApprovalRequest;
import com.acme.subscriptions.v1.Subscription;
import com.acme.subscriptions.v1.SubscriptionServiceGrpc;
import com.acme.subscriptions.v1.UpdateSubscriptionRequest;
import com.acme.suppliers.v1.RetrySupplierWorkflowRequest;
import com.acme.suppliers.v1.SupplierWorkflowServiceGrpc;
import com.acme.treasury.v1.BankTransferValidationServiceGrpc;
import com.acme.treasury.v1.ValidateBankTransferRequest;
import com.acme.workplaces.v1.Building;
import com.acme.workplaces.v1.BuildingCalculationServiceGrpc;
import com.acme.workplaces.v1.CompareBuildingOptionsRequest;

/** Reads acme.suppliers.v1.SupplierWorkflowService/RetrySupplierWorkflow and hands what it keeps to the sink of its kind. */
final class ReplaySupplierWorkflowId {
    private ReplaySupplierWorkflowId() {}

    /** What the job keeps of each RetrySupplierWorkflow response. */
    record Snapshot(String supplierId, String correlationId, String status, String outcomeStatus) {}

    /** Hands each snapshot on, after noting it. */
    abstract static class Sink {
        final void deliver(Snapshot snapshot) {
            System.out.println("handing off " + snapshot.supplierId());
            perform(snapshot);
        }

        protected abstract void perform(Snapshot snapshot);
    }

    /** Writes snapshots to acme.insurance.v1.ClaimApprovalService. */
    static final class ClaimApprovalSink extends Sink {
        private final ClaimApprovalServiceGrpc.ClaimApprovalServiceBlockingStub stub;

        ClaimApprovalSink(ChannelRegistry channels) {
            this.stub = ClaimApprovalServiceGrpc.newBlockingStub(channels.lookup("acme.insurance.v1.ClaimApprovalService"));
        }

        @Override
        protected void perform(Snapshot snapshot) {
            stub.delegateClaimApproval(DelegateClaimApprovalRequest.newBuilder()
                    .setClaimId(snapshot.correlationId())
                    .setDetails(DelegateClaimApprovalRequest.Details.newBuilder().setApproverEmail(snapshot.supplierId()))
                    .setClaim(Claim.newBuilder().setClaimId(snapshot.status()))
                    .build());
        }
    }

    /** Writes snapshots to acme.subscriptions.v1.SubscriptionService. */
    static final class SubscriptionSink extends Sink {
        private final SubscriptionServiceGrpc.SubscriptionServiceBlockingStub stub;

        SubscriptionSink(ChannelRegistry channels) {
            this.stub = SubscriptionServiceGrpc.newBlockingStub(channels.lookup("acme.subscriptions.v1.SubscriptionService"));
        }

        @Override
        protected void perform(Snapshot snapshot) {
            stub.updateSubscription(UpdateSubscriptionRequest.newBuilder()
                    .setSubscription(Subscription.newBuilder().setSubscriptionId(snapshot.status()).setCurrencyCode(snapshot.outcomeStatus()))
                    .build());
        }
    }

    /** Passes snapshots to acme.workplaces.v1.BuildingCalculationService. */
    static final class BuildingCalculationSink extends Sink {
        private final BuildingCalculationServiceGrpc.BuildingCalculationServiceBlockingStub stub;

        BuildingCalculationSink(ChannelRegistry channels) {
            this.stub = BuildingCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.workplaces.v1.BuildingCalculationService"));
        }

        @Override
        protected void perform(Snapshot snapshot) {
            stub.compareBuildingOptions(CompareBuildingOptionsRequest.newBuilder()
                    .setBuilding(Building.newBuilder().setName(snapshot.status()).setBuildingId(snapshot.outcomeStatus()))
                    .setBuildingId(snapshot.supplierId())
                    .build());
        }
    }

    /** Sends snapshots to acme.treasury.v1.BankTransferValidationService. */
    static final class BankTransferValidationSink extends Sink {
        private final BankTransferValidationServiceGrpc.BankTransferValidationServiceBlockingStub stub;

        BankTransferValidationSink(ChannelRegistry channels) {
            this.stub = BankTransferValidationServiceGrpc.newBlockingStub(channels.lookup("acme.treasury.v1.BankTransferValidationService"));
        }

        @Override
        protected void perform(Snapshot snapshot) {
            stub.validateBankTransfer(ValidateBankTransferRequest.newBuilder()
                    .setReason(snapshot.status())
                    .setBankTransferId(snapshot.correlationId())
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var source = SupplierWorkflowServiceGrpc.newBlockingStub(channels.lookup("acme.suppliers.v1.SupplierWorkflowService"));
        var found = source.retrySupplierWorkflow(RetrySupplierWorkflowRequest.newBuilder().setSupplierId("main-replay-supplier-workflow-id").build());
        Snapshot snapshot = new Snapshot(
                found.getSupplier().getSupplierId(),
                found.getResult().getCorrelationId(),
                found.getResult().getStatus(),
                found.getOutcome().getStatus());
        Sink sink = new SubscriptionSink(channels);
        sink.deliver(snapshot);
    }
}
