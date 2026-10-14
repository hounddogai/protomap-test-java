package com.acme.finance.ops.fpnareplicator;

import com.acme.common.v1.PageRequest;
import com.acme.compliance.v1.CloneComplianceCaseRequest;
import com.acme.compliance.v1.ComplianceCase;
import com.acme.compliance.v1.ComplianceCaseServiceGrpc;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.financeportal.v1.CloneFinanceWorkspaceRequest;
import com.acme.financeportal.v1.FinanceWorkspace;
import com.acme.financeportal.v1.FinanceWorkspaceServiceGrpc;
import com.acme.sellers.v1.FindSellersRequest;
import com.acme.sellers.v1.SellerQueryServiceGrpc;
import com.acme.suppliers.v1.DeleteSupplierRequest;
import com.acme.suppliers.v1.SupplierServiceGrpc;

/** Reads acme.suppliers.v1.SupplierService/DeleteSupplier and hands what it keeps to the handoff of its kind. */
final class PropagateSupplierStatus {
    private PropagateSupplierStatus() {}

    /** What the job keeps of each DeleteSupplier response. */
    record Row(String status, String message, String correlationId) {}

    /** Where the job hands each row. */
    interface Handoff {
        void deliver(Row row);
    }

    /** Sends rows to acme.sellers.v1.SellerQueryService. */
    static final class SellerQueryHandoff implements Handoff {
        private final SellerQueryServiceGrpc.SellerQueryServiceBlockingStub stub;

        SellerQueryHandoff(ChannelRegistry channels) {
            this.stub = SellerQueryServiceGrpc.newBlockingStub(channels.lookup("acme.sellers.v1.SellerQueryService"));
        }

        @Override
        public void deliver(Row row) {
            stub.findSellers(FindSellersRequest.newBuilder()
                    .setFilter(FindSellersRequest.Filter.newBuilder().setRegion(row.status()))
                    .setPage(PageRequest.newBuilder().setPageToken(row.correlationId()))
                    .build());
        }
    }

    /** Passes rows to acme.financeportal.v1.FinanceWorkspaceService. */
    static final class FinanceWorkspaceHandoff implements Handoff {
        private final FinanceWorkspaceServiceGrpc.FinanceWorkspaceServiceBlockingStub stub;

        FinanceWorkspaceHandoff(ChannelRegistry channels) {
            this.stub = FinanceWorkspaceServiceGrpc.newBlockingStub(channels.lookup("acme.financeportal.v1.FinanceWorkspaceService"));
        }

        @Override
        public void deliver(Row row) {
            stub.cloneFinanceWorkspace(CloneFinanceWorkspaceRequest.newBuilder()
                    .setFinanceWorkspace(FinanceWorkspace.newBuilder().setFinanceWorkspaceId(row.message()).setSubject(row.status()))
                    .setRequestId(row.correlationId())
                    .build());
        }
    }

    /** Sends rows to acme.compliance.v1.ComplianceCaseService. */
    static final class ComplianceCaseHandoff implements Handoff {
        private final ComplianceCaseServiceGrpc.ComplianceCaseServiceBlockingStub stub;

        ComplianceCaseHandoff(ChannelRegistry channels) {
            this.stub = ComplianceCaseServiceGrpc.newBlockingStub(channels.lookup("acme.compliance.v1.ComplianceCaseService"));
        }

        @Override
        public void deliver(Row row) {
            stub.cloneComplianceCase(CloneComplianceCaseRequest.newBuilder()
                    .setComplianceCase(ComplianceCase.newBuilder().setComplianceCaseId(row.status()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var source = SupplierServiceGrpc.newBlockingStub(channels.lookup("acme.suppliers.v1.SupplierService"));
        var got = source.deleteSupplier(DeleteSupplierRequest.newBuilder().setReason("default-propagate-supplier-status").build());
        Row row = new Row(
                got.getResult().getStatus(),
                got.getResult().getMessage(),
                Text.normalize(got.getResult().getCorrelationId()));
        handPropagateSupplierStatus("finance-workspace", row, channels);
    }

    /** Hands a row to the handoff of its kind. */
    static void handPropagateSupplierStatus(String kind, Row row, ChannelRegistry channels) {
        Handoff handoff = switch (kind) {
            case "seller-query" -> new SellerQueryHandoff(channels);
            case "finance-workspace" -> new FinanceWorkspaceHandoff(channels);
            case "compliance-case" -> new ComplianceCaseHandoff(channels);
            default -> throw new IllegalArgumentException("unknown kind " + kind);
        };
        handoff.deliver(row);
    }
}
