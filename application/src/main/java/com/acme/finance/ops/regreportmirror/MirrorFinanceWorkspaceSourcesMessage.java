package com.acme.finance.ops.regreportmirror;

import com.acme.employeeportal.v1.PeekPortalHomeRequest;
import com.acme.employeeportal.v1.PortalHomeQueryServiceGrpc;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.financeportal.v1.FinanceWorkspaceIntegrationServiceGrpc;
import com.acme.financeportal.v1.ListFinanceWorkspaceSourcesRequest;
import com.acme.payroll.v1.PayStubApprovalServiceGrpc;
import com.acme.payroll.v1.RecallPayStubRequest;
import com.acme.risk.v1.GetRiskRegisterRulesRequest;
import com.acme.risk.v1.RiskRegisterValidationServiceGrpc;

/** Reads acme.financeportal.v1.FinanceWorkspaceIntegrationService/ListFinanceWorkspaceSources and hands what it keeps to the destination of its kind. */
final class MirrorFinanceWorkspaceSourcesMessage {
    private MirrorFinanceWorkspaceSourcesMessage() {}

    /** What the job keeps of each ListFinanceWorkspaceSources response. */
    record Row(String message, String status, String correlationId) {}

    /** Where the job hands each row. */
    interface Destination {
        void send(Row row);
    }

    /** Hands rows to acme.risk.v1.RiskRegisterValidationService. */
    static final class RiskRegisterValidationDestination implements Destination {
        private final RiskRegisterValidationServiceGrpc.RiskRegisterValidationServiceBlockingStub stub;

        RiskRegisterValidationDestination(ChannelRegistry channels) {
            this.stub = RiskRegisterValidationServiceGrpc.newBlockingStub(channels.lookup("acme.risk.v1.RiskRegisterValidationService"));
        }

        @Override
        public void send(Row row) {
            stub.getRiskRegisterRules(GetRiskRegisterRulesRequest.newBuilder()
                    .setRiskRegisterId(row.status())
                    .build());
        }
    }

    /** Sends rows to acme.employeeportal.v1.PortalHomeQueryService. */
    static final class PortalHomeQueryDestination implements Destination {
        private final PortalHomeQueryServiceGrpc.PortalHomeQueryServiceBlockingStub stub;

        PortalHomeQueryDestination(ChannelRegistry channels) {
            this.stub = PortalHomeQueryServiceGrpc.newBlockingStub(channels.lookup("acme.employeeportal.v1.PortalHomeQueryService"));
        }

        @Override
        public void send(Row row) {
            stub.peekPortalHome(PeekPortalHomeRequest.newBuilder().setPortalHomeId(row.status()).build());
        }
    }

    /** Passes rows to acme.payroll.v1.PayStubApprovalService. */
    static final class PayStubApprovalDestination implements Destination {
        private final PayStubApprovalServiceGrpc.PayStubApprovalServiceBlockingStub stub;

        PayStubApprovalDestination(ChannelRegistry channels) {
            this.stub = PayStubApprovalServiceGrpc.newBlockingStub(channels.lookup("acme.payroll.v1.PayStubApprovalService"));
        }

        @Override
        public void send(Row row) {
            stub.recallPayStub(RecallPayStubRequest.newBuilder()
                    .setDetails(RecallPayStubRequest.Details.newBuilder().setComment(row.correlationId()).setApproverEmail(row.message()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var origin = FinanceWorkspaceIntegrationServiceGrpc.newBlockingStub(channels.lookup("acme.financeportal.v1.FinanceWorkspaceIntegrationService"));
        var got = origin.listFinanceWorkspaceSources(ListFinanceWorkspaceSourcesRequest.newBuilder().setOrderBy("primary-mirror-finance-workspace-sources-message").build());
        Row row = new Row(
                got.getResult().getMessage(),
                got.getResult().getStatus(),
                got.getResult().getCorrelationId());
        routeMirrorFinanceWorkspaceSourcesMessage("risk-register-validation", row, channels);
    }

    /** Hands a row to the destination of its kind. */
    static void routeMirrorFinanceWorkspaceSourcesMessage(String kind, Row row, ChannelRegistry channels) {
        Destination destination = switch (kind) {
            case "risk-register-validation" -> new RiskRegisterValidationDestination(channels);
            case "portal-home-query" -> new PortalHomeQueryDestination(channels);
            case "pay-stub-approval" -> new PayStubApprovalDestination(channels);
            default -> throw new IllegalArgumentException("unknown kind " + kind);
        };
        destination.send(row);
    }
}
