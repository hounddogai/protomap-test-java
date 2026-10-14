package com.acme.finance.ops.creditreconciler;

import com.acme.collections.v1.RetryWriteOffWorkflowRequest;
import com.acme.collections.v1.WriteOffWorkflowServiceGrpc;
import com.acme.contracts.v1.ContractApprovalServiceGrpc;
import com.acme.contracts.v1.ContractClauseWorkflowServiceGrpc;
import com.acme.contracts.v1.RecallContractRequest;
import com.acme.contracts.v1.RetryContractClauseWorkflowRequest;
import com.acme.customers.v1.CustomerServiceGrpc;
import com.acme.customers.v1.SearchCustomersRequest;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.seating.v1.QuoteSeatMapRequest;
import com.acme.seating.v1.SeatMap;
import com.acme.seating.v1.SeatMapCalculationServiceGrpc;
import java.util.List;

/** Reads acme.contracts.v1.ContractApprovalService/RecallContract and hands what it keeps to the target of its kind. */
final class SettleContractId {
    private SettleContractId() {}

    /** What the job keeps of each RecallContract response. */
    record Fields(String referenceId, String contractId) {}

    /** Where the job hands each item. */
    interface Target {
        void deliver(Fields item);
    }

    /** Passes items to acme.seating.v1.SeatMapCalculationService. */
    static final class SeatMapCalculationTarget implements Target {
        private final SeatMapCalculationServiceGrpc.SeatMapCalculationServiceBlockingStub stub;

        SeatMapCalculationTarget(ChannelRegistry channels) {
            this.stub = SeatMapCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.seating.v1.SeatMapCalculationService"));
        }

        @Override
        public void deliver(Fields item) {
            stub.quoteSeatMap(QuoteSeatMapRequest.newBuilder()
                    .setSeatMap(SeatMap.newBuilder().setSeatMapId(item.contractId()))
                    .setReason(item.referenceId())
                    .build());
        }
    }

    /** Hands items to acme.collections.v1.WriteOffWorkflowService. */
    static final class WriteOffWorkflowTarget implements Target {
        private final WriteOffWorkflowServiceGrpc.WriteOffWorkflowServiceBlockingStub stub;

        WriteOffWorkflowTarget(ChannelRegistry channels) {
            this.stub = WriteOffWorkflowServiceGrpc.newBlockingStub(channels.lookup("acme.collections.v1.WriteOffWorkflowService"));
        }

        @Override
        public void deliver(Fields item) {
            stub.retryWriteOffWorkflow(RetryWriteOffWorkflowRequest.newBuilder()
                    .setDetails(RetryWriteOffWorkflowRequest.Details.newBuilder().setInitiatedBy(item.referenceId()))
                    .setReason(item.contractId())
                    .build());
        }
    }

    /** Sends items to acme.contracts.v1.ContractClauseWorkflowService. */
    static final class ContractClauseWorkflowTarget implements Target {
        private final ContractClauseWorkflowServiceGrpc.ContractClauseWorkflowServiceBlockingStub stub;

        ContractClauseWorkflowTarget(ChannelRegistry channels) {
            this.stub = ContractClauseWorkflowServiceGrpc.newBlockingStub(channels.lookup("acme.contracts.v1.ContractClauseWorkflowService"));
        }

        @Override
        public void deliver(Fields item) {
            stub.retryContractClauseWorkflow(RetryContractClauseWorkflowRequest.newBuilder()
                    .setDetails(RetryContractClauseWorkflowRequest.Details.newBuilder().setInitiatedBy(item.referenceId()))
                    .setContractClauseId(item.contractId())
                    .build());
        }
    }

    /** Writes items to acme.customers.v1.CustomerService. */
    static final class CustomerTarget implements Target {
        private final CustomerServiceGrpc.CustomerServiceBlockingStub stub;

        CustomerTarget(ChannelRegistry channels) {
            this.stub = CustomerServiceGrpc.newBlockingStub(channels.lookup("acme.customers.v1.CustomerService"));
        }

        @Override
        public void deliver(Fields item) {
            stub.searchCustomers(SearchCustomersRequest.newBuilder()
                    .setFilter(SearchCustomersRequest.Filter.newBuilder().setQuery(item.contractId()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var origin = ContractApprovalServiceGrpc.newBlockingStub(channels.lookup("acme.contracts.v1.ContractApprovalService"));
        var reply = origin.recallContract(RecallContractRequest.newBuilder().setReason("default-settle-contract-id").build());
        Fields item = new Fields(reply.getOutcome().getReferenceId(), reply.getContract().getContractId());
        List<Target> chain = List.of(
                new SeatMapCalculationTarget(channels),
                new WriteOffWorkflowTarget(channels),
                new ContractClauseWorkflowTarget(channels),
                new CustomerTarget(channels));
        chain.get(2).deliver(item);
    }
}
