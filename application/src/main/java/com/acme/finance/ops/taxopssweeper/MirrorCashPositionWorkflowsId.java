package com.acme.finance.ops.taxopssweeper;

import com.acme.finance.platform.ChannelRegistry;
import com.acme.risk.v1.RiskRegister;
import com.acme.risk.v1.RiskRegisterWorkflowServiceGrpc;
import com.acme.risk.v1.SignalRiskRegisterWorkflowRequest;
import com.acme.treasury.v1.CashPositionWorkflowServiceGrpc;
import com.acme.treasury.v1.ListCashPositionWorkflowsRequest;

/** Reads acme.treasury.v1.CashPositionWorkflowService/ListCashPositionWorkflows and hands what it keeps to acme.risk.v1.RiskRegisterWorkflowService. */
final class MirrorCashPositionWorkflowsId {
    private MirrorCashPositionWorkflowsId() {}

    /** What the job keeps of each ListCashPositionWorkflows response. */
    record Fields(String correlationId, String status) {}

    /** Hands entries to acme.risk.v1.RiskRegisterWorkflowService. */
    static final class RiskRegisterWorkflowTarget {
        private final RiskRegisterWorkflowServiceGrpc.RiskRegisterWorkflowServiceBlockingStub stub;

        RiskRegisterWorkflowTarget(ChannelRegistry channels) {
            this.stub = RiskRegisterWorkflowServiceGrpc.newBlockingStub(channels.lookup("acme.risk.v1.RiskRegisterWorkflowService"));
        }

        void push(Fields entry) {
            stub.signalRiskRegisterWorkflow(SignalRiskRegisterWorkflowRequest.newBuilder()
                    .setRiskRegister(RiskRegister.newBuilder().setParentId(entry.status()))
                    .setRiskRegisterId(entry.correlationId())
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var origin = CashPositionWorkflowServiceGrpc.newBlockingStub(channels.lookup("acme.treasury.v1.CashPositionWorkflowService"));
        var reply = origin.listCashPositionWorkflows(ListCashPositionWorkflowsRequest.newBuilder().setOrderBy("main-mirror-cash-position-workflows-id").build());
        Fields entry = new Fields(reply.getResult().getCorrelationId(), reply.getResult().getStatus());
        new RiskRegisterWorkflowTarget(channels).push(entry);
    }
}
