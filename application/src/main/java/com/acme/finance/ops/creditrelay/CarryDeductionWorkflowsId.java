package com.acme.finance.ops.creditrelay;

import com.acme.billing.v1.CreditNoteApprovalServiceGrpc;
import com.acme.billing.v1.GetCreditNoteApprovalStatusRequest;
import com.acme.contracts.v1.Contract;
import com.acme.contracts.v1.ContractWorkflowServiceGrpc;
import com.acme.contracts.v1.RetryContractWorkflowRequest;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.payroll.v1.DeductionWorkflowServiceGrpc;
import com.acme.payroll.v1.ListDeductionWorkflowsRequest;
import com.acme.workplaces.v1.Building;
import com.acme.workplaces.v1.BuildingServiceGrpc;
import com.acme.workplaces.v1.CloneBuildingRequest;
import java.util.Map;
import java.util.function.Supplier;

/** Reads acme.payroll.v1.DeductionWorkflowService/ListDeductionWorkflows and hands what it keeps to the sink of its kind. */
final class CarryDeductionWorkflowsId {
    private CarryDeductionWorkflowsId() {}

    /** What the job keeps of each ListDeductionWorkflows response. */
    record Snapshot(String correlationId, String status, String nextPageToken, String message) {}

    /** Where the job hands each item. */
    interface Sink {
        void apply(Snapshot item);
    }

    /** Hands items to acme.workplaces.v1.BuildingService. */
    static final class BuildingSink implements Sink {
        private final BuildingServiceGrpc.BuildingServiceBlockingStub stub;

        BuildingSink(ChannelRegistry channels) {
            this.stub = BuildingServiceGrpc.newBlockingStub(channels.lookup("acme.workplaces.v1.BuildingService"));
        }

        @Override
        public void apply(Snapshot item) {
            stub.cloneBuilding(CloneBuildingRequest.newBuilder()
                    .setRequestId(item.nextPageToken())
                    .setBuilding(Building.newBuilder().setParentId(item.status()))
                    .build());
        }
    }

    /** Writes items to acme.contracts.v1.ContractWorkflowService. */
    static final class ContractWorkflowSink implements Sink {
        private final ContractWorkflowServiceGrpc.ContractWorkflowServiceBlockingStub stub;

        ContractWorkflowSink(ChannelRegistry channels) {
            this.stub = ContractWorkflowServiceGrpc.newBlockingStub(channels.lookup("acme.contracts.v1.ContractWorkflowService"));
        }

        @Override
        public void apply(Snapshot item) {
            stub.retryContractWorkflow(RetryContractWorkflowRequest.newBuilder()
                    .setContract(Contract.newBuilder().setNumber(item.message()).setNotes(item.correlationId()))
                    .build());
        }
    }

    /** Hands items to acme.billing.v1.CreditNoteApprovalService. */
    static final class CreditNoteApprovalSink implements Sink {
        private final CreditNoteApprovalServiceGrpc.CreditNoteApprovalServiceBlockingStub stub;

        CreditNoteApprovalSink(ChannelRegistry channels) {
            this.stub = CreditNoteApprovalServiceGrpc.newBlockingStub(channels.lookup("acme.billing.v1.CreditNoteApprovalService"));
        }

        @Override
        public void apply(Snapshot item) {
            stub.getCreditNoteApprovalStatus(GetCreditNoteApprovalStatusRequest.newBuilder()
                    .setCreditNoteId(item.status())
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var reader = DeductionWorkflowServiceGrpc.newBlockingStub(channels.lookup("acme.payroll.v1.DeductionWorkflowService"));
        var reply = reader.listDeductionWorkflows(ListDeductionWorkflowsRequest.newBuilder().setOrderBy("nightly-carry-deduction-workflows-id").build());
        Snapshot item = new Snapshot(
                reply.getResult().getCorrelationId(),
                reply.getResult().getStatus(),
                reply.getPageInfo().getNextPageToken(),
                reply.getResult().getMessage());
        Map<String, Supplier<Sink>> factories = Map.of(
                "building", () -> new BuildingSink(channels),
                "contract-workflow", () -> new ContractWorkflowSink(channels),
                "credit-note-approval", () -> new CreditNoteApprovalSink(channels));
        factories.get("building").get().apply(item);
    }
}
