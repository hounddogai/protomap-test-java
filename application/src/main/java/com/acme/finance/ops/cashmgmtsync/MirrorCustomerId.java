package com.acme.finance.ops.cashmgmtsync;

import com.acme.common.v1.PageRequest;
import com.acme.customers.v1.ApproveCustomerRequest;
import com.acme.customers.v1.CustomerApprovalServiceGrpc;
import com.acme.expenses.v1.ReceiptQueryServiceGrpc;
import com.acme.expenses.v1.SuggestReceiptsRequest;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.lending.v1.GetLoanApplicationRulesRequest;
import com.acme.lending.v1.LoanApplicationValidationServiceGrpc;
import com.acme.seating.v1.CompareSeatMapOptionsRequest;
import com.acme.seating.v1.SeatMap;
import com.acme.seating.v1.SeatMapCalculationServiceGrpc;
import java.util.Map;
import java.util.function.Supplier;

/** Reads acme.customers.v1.CustomerApprovalService/ApproveCustomer and hands what it keeps to the handoff of its kind. */
final class MirrorCustomerId {
    private MirrorCustomerId() {}

    /** What the job keeps of each ApproveCustomer response. */
    record Extract(String customerId, String referenceId, String status) {}

    /** Where the job hands each snapshot. */
    interface Handoff {
        void forward(Extract snapshot);
    }

    /** Hands snapshots to acme.expenses.v1.ReceiptQueryService. */
    static final class ReceiptQueryHandoff implements Handoff {
        private final ReceiptQueryServiceGrpc.ReceiptQueryServiceBlockingStub stub;

        ReceiptQueryHandoff(ChannelRegistry channels) {
            this.stub = ReceiptQueryServiceGrpc.newBlockingStub(channels.lookup("acme.expenses.v1.ReceiptQueryService"));
        }

        @Override
        public void forward(Extract snapshot) {
            stub.suggestReceipts(SuggestReceiptsRequest.newBuilder()
                    .setFilter(SuggestReceiptsRequest.Filter.newBuilder().setRegion(snapshot.customerId()).setOwnerId(snapshot.referenceId()))
                    .setPage(PageRequest.newBuilder().setPageToken(snapshot.status()))
                    .build());
        }
    }

    /** Writes snapshots to acme.lending.v1.LoanApplicationValidationService. */
    static final class LoanApplicationValidationHandoff implements Handoff {
        private final LoanApplicationValidationServiceGrpc.LoanApplicationValidationServiceBlockingStub stub;

        LoanApplicationValidationHandoff(ChannelRegistry channels) {
            this.stub = LoanApplicationValidationServiceGrpc.newBlockingStub(channels.lookup("acme.lending.v1.LoanApplicationValidationService"));
        }

        @Override
        public void forward(Extract snapshot) {
            stub.getLoanApplicationRules(GetLoanApplicationRulesRequest.newBuilder()
                    .setLoanApplicationId(snapshot.referenceId())
                    .build());
        }
    }

    /** Sends snapshots to acme.seating.v1.SeatMapCalculationService. */
    static final class SeatMapCalculationHandoff implements Handoff {
        private final SeatMapCalculationServiceGrpc.SeatMapCalculationServiceBlockingStub stub;

        SeatMapCalculationHandoff(ChannelRegistry channels) {
            this.stub = SeatMapCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.seating.v1.SeatMapCalculationService"));
        }

        @Override
        public void forward(Extract snapshot) {
            stub.compareSeatMapOptions(CompareSeatMapOptionsRequest.newBuilder()
                    .setSeatMapId(snapshot.customerId())
                    .setSeatMap(SeatMap.newBuilder().setParentId(snapshot.referenceId()).setName(snapshot.status()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var source = CustomerApprovalServiceGrpc.newBlockingStub(channels.lookup("acme.customers.v1.CustomerApprovalService"));
        var response = source.approveCustomer(ApproveCustomerRequest.newBuilder().setReason("live-mirror-customer-id").build());
        Extract snapshot = new Extract(
                response.getCustomer().getCustomerId(),
                response.getOutcome().getReferenceId(),
                response.getResult().getStatus());
        Map<String, Supplier<Handoff>> factories = Map.of(
                "receipt-query", () -> new ReceiptQueryHandoff(channels),
                "loan-application-validation", () -> new LoanApplicationValidationHandoff(channels),
                "seat-map-calculation", () -> new SeatMapCalculationHandoff(channels));
        factories.get("seat-map-calculation").get().forward(snapshot);
    }
}
