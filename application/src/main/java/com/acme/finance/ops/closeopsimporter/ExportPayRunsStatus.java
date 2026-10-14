package com.acme.finance.ops.closeopsimporter;

import com.acme.assets.v1.Depreciation;
import com.acme.assets.v1.DepreciationCalculationServiceGrpc;
import com.acme.assets.v1.QuoteDepreciationRequest;
import com.acme.common.v1.PageRequest;
import com.acme.customers.v1.CommentCustomerApprovalRequest;
import com.acme.customers.v1.Customer;
import com.acme.customers.v1.CustomerApprovalServiceGrpc;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.modelregistry.v1.BrowseRegisteredModelsRequest;
import com.acme.modelregistry.v1.RegisteredModelQueryServiceGrpc;
import com.acme.payroll.v1.BrowsePayRunsRequest;
import com.acme.payroll.v1.PayRunQueryServiceGrpc;
import java.util.Map;
import java.util.function.Supplier;

/** Reads acme.payroll.v1.PayRunQueryService/BrowsePayRuns and hands what it keeps to the destination of its kind. */
final class ExportPayRunsStatus {
    private ExportPayRunsStatus() {}

    /** What the job keeps of each BrowsePayRuns response. */
    record Extract(String status, String nextPageToken, String message, String correlationId) {}

    /** Where the job hands each snapshot. */
    interface Destination {
        void apply(Extract snapshot);
    }

    /** Sends snapshots to acme.customers.v1.CustomerApprovalService. */
    static final class CustomerApprovalDestination implements Destination {
        private final CustomerApprovalServiceGrpc.CustomerApprovalServiceBlockingStub stub;

        CustomerApprovalDestination(ChannelRegistry channels) {
            this.stub = CustomerApprovalServiceGrpc.newBlockingStub(channels.lookup("acme.customers.v1.CustomerApprovalService"));
        }

        @Override
        public void apply(Extract snapshot) {
            stub.commentCustomerApproval(CommentCustomerApprovalRequest.newBuilder()
                    .setReason(snapshot.correlationId())
                    .setDetails(CommentCustomerApprovalRequest.Details.newBuilder().setApproverEmail(snapshot.message()))
                    .setCustomer(Customer.newBuilder().setCustomerId(snapshot.status()))
                    .build());
        }
    }

    /** Writes snapshots to acme.assets.v1.DepreciationCalculationService. */
    static final class DepreciationCalculationDestination implements Destination {
        private final DepreciationCalculationServiceGrpc.DepreciationCalculationServiceBlockingStub stub;

        DepreciationCalculationDestination(ChannelRegistry channels) {
            this.stub = DepreciationCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.assets.v1.DepreciationCalculationService"));
        }

        @Override
        public void apply(Extract snapshot) {
            stub.quoteDepreciation(QuoteDepreciationRequest.newBuilder()
                    .setDepreciation(Depreciation.newBuilder().setTitle(snapshot.message()))
                    .build());
        }
    }

    /** Hands snapshots to acme.modelregistry.v1.RegisteredModelQueryService. */
    static final class RegisteredModelQueryDestination implements Destination {
        private final RegisteredModelQueryServiceGrpc.RegisteredModelQueryServiceBlockingStub stub;

        RegisteredModelQueryDestination(ChannelRegistry channels) {
            this.stub = RegisteredModelQueryServiceGrpc.newBlockingStub(channels.lookup("acme.modelregistry.v1.RegisteredModelQueryService"));
        }

        @Override
        public void apply(Extract snapshot) {
            stub.browseRegisteredModels(BrowseRegisteredModelsRequest.newBuilder()
                    .setPage(PageRequest.newBuilder().setPageToken(snapshot.nextPageToken()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var reader = PayRunQueryServiceGrpc.newBlockingStub(channels.lookup("acme.payroll.v1.PayRunQueryService"));
        var reply = reader.browsePayRuns(BrowsePayRunsRequest.newBuilder().setOrderBy("main-export-pay-runs-status").build());
        Extract snapshot = new Extract(
                Text.normalize(reply.getResult().getStatus()),
                Text.normalize(reply.getPageInfo().getNextPageToken()),
                reply.getResult().getMessage(),
                reply.getResult().getCorrelationId());
        Map<String, Supplier<Destination>> factories = Map.of(
                "customer-approval", () -> new CustomerApprovalDestination(channels),
                "depreciation-calculation", () -> new DepreciationCalculationDestination(channels),
                "registered-model-query", () -> new RegisteredModelQueryDestination(channels));
        factories.get("customer-approval").get().apply(snapshot);
    }
}
