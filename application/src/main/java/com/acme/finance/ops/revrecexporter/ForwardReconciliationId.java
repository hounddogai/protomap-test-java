package com.acme.finance.ops.revrecexporter;

import com.acme.accounting.v1.AllocationWorkflowServiceGrpc;
import com.acme.accounting.v1.ListAllocationWorkflowsRequest;
import com.acme.accounting.v1.PreviewReconciliationRequest;
import com.acme.accounting.v1.ReconciliationValidationServiceGrpc;
import com.acme.common.v1.PageRequest;
import com.acme.customers.v1.CommentCustomerApprovalRequest;
import com.acme.customers.v1.CustomerApprovalServiceGrpc;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.suppliers.v1.GetSupplierContractApprovalStatusRequest;
import com.acme.suppliers.v1.SupplierContractApprovalServiceGrpc;
import com.acme.treasury.v1.LiquidityForecast;
import com.acme.treasury.v1.LiquidityForecastValidationServiceGrpc;
import com.acme.treasury.v1.PreviewLiquidityForecastRequest;

/** Reads acme.accounting.v1.ReconciliationValidationService/PreviewReconciliation and hands what it keeps to the handoff of its kind. */
final class ForwardReconciliationId {
    private ForwardReconciliationId() {}

    /** What the job keeps of each PreviewReconciliation response. */
    record Entry(String reconciliationId, String referenceId, String correlationId, String subject) {}

    /** Hands each row on, after noting it. */
    abstract static class Handoff {
        final void deliver(Entry row) {
            System.out.println("handing off " + row.reconciliationId());
            perform(row);
        }

        protected abstract void perform(Entry row);
    }

    /** Sends rows to acme.customers.v1.CustomerApprovalService. */
    static final class CustomerApprovalHandoff extends Handoff {
        private final CustomerApprovalServiceGrpc.CustomerApprovalServiceBlockingStub stub;

        CustomerApprovalHandoff(ChannelRegistry channels) {
            this.stub = CustomerApprovalServiceGrpc.newBlockingStub(channels.lookup("acme.customers.v1.CustomerApprovalService"));
        }

        @Override
        protected void perform(Entry row) {
            stub.commentCustomerApproval(CommentCustomerApprovalRequest.newBuilder()
                    .setDetails(CommentCustomerApprovalRequest.Details.newBuilder().setApproverEmail(row.referenceId()))
                    .build());
        }
    }

    /** Writes rows to acme.suppliers.v1.SupplierContractApprovalService. */
    static final class SupplierContractApprovalHandoff extends Handoff {
        private final SupplierContractApprovalServiceGrpc.SupplierContractApprovalServiceBlockingStub stub;

        SupplierContractApprovalHandoff(ChannelRegistry channels) {
            this.stub = SupplierContractApprovalServiceGrpc.newBlockingStub(channels.lookup("acme.suppliers.v1.SupplierContractApprovalService"));
        }

        @Override
        protected void perform(Entry row) {
            stub.getSupplierContractApprovalStatus(GetSupplierContractApprovalStatusRequest.newBuilder()
                    .setSupplierContractId(row.reconciliationId())
                    .build());
        }
    }

    /** Sends rows to acme.treasury.v1.LiquidityForecastValidationService. */
    static final class LiquidityForecastValidationHandoff extends Handoff {
        private final LiquidityForecastValidationServiceGrpc.LiquidityForecastValidationServiceBlockingStub stub;

        LiquidityForecastValidationHandoff(ChannelRegistry channels) {
            this.stub = LiquidityForecastValidationServiceGrpc.newBlockingStub(channels.lookup("acme.treasury.v1.LiquidityForecastValidationService"));
        }

        @Override
        protected void perform(Entry row) {
            stub.previewLiquidityForecast(PreviewLiquidityForecastRequest.newBuilder()
                    .setLiquidityForecast(LiquidityForecast.newBuilder().setNotes(row.correlationId()))
                    .build());
        }
    }

    /** Passes rows to acme.accounting.v1.AllocationWorkflowService. */
    static final class AllocationWorkflowHandoff extends Handoff {
        private final AllocationWorkflowServiceGrpc.AllocationWorkflowServiceBlockingStub stub;

        AllocationWorkflowHandoff(ChannelRegistry channels) {
            this.stub = AllocationWorkflowServiceGrpc.newBlockingStub(channels.lookup("acme.accounting.v1.AllocationWorkflowService"));
        }

        @Override
        protected void perform(Entry row) {
            stub.listAllocationWorkflows(ListAllocationWorkflowsRequest.newBuilder()
                    .setPage(PageRequest.newBuilder().setPageToken(row.reconciliationId()))
                    .setFilter(ListAllocationWorkflowsRequest.Filter.newBuilder().setOwnerId(row.subject()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var origin = ReconciliationValidationServiceGrpc.newBlockingStub(channels.lookup("acme.accounting.v1.ReconciliationValidationService"));
        var reply = origin.previewReconciliation(PreviewReconciliationRequest.newBuilder().setReason("current-forward-reconciliation-id").build());
        Entry row = new Entry(
                Text.normalize(reply.getReconciliation().getReconciliationId()),
                reply.getOutcome().getReferenceId(),
                Text.normalize(reply.getResult().getCorrelationId()),
                reply.getReconciliation().getSubject());
        Handoff handoff = new LiquidityForecastValidationHandoff(channels);
        handoff.deliver(row);
    }
}
