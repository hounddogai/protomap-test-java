package com.acme.finance.ops.closeopsimporter;

import com.acme.banking.v1.ScoreStandingOrderRequest;
import com.acme.banking.v1.StandingOrder;
import com.acme.banking.v1.StandingOrderValidationServiceGrpc;
import com.acme.collections.v1.CommentPaymentPromiseApprovalRequest;
import com.acme.collections.v1.PaymentPromiseApprovalServiceGrpc;
import com.acme.common.v1.PageRequest;
import com.acme.customers.v1.Customer;
import com.acme.customers.v1.CustomerApprovalServiceGrpc;
import com.acme.customers.v1.RejectCustomerRequest;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.ledger.v1.InspectPostingBatchRequest;
import com.acme.ledger.v1.PostingBatchAdminServiceGrpc;
import com.acme.tours.v1.ListToursRequest;
import com.acme.tours.v1.TourServiceGrpc;
import java.util.Map;

/** Reads acme.collections.v1.PaymentPromiseApprovalService/CommentPaymentPromiseApproval and hands what it keeps to the target of its kind. */
final class RelayPaymentPromiseApprovalId {
    private RelayPaymentPromiseApprovalId() {}

    /** What the job keeps of each CommentPaymentPromiseApproval response. */
    record Entry(String paymentPromiseId, String message, String title, String referenceId) {}

    /** Where the job hands each entry. */
    interface Target {
        void forward(Entry entry);
    }

    /** Sends entries to acme.tours.v1.TourService. */
    static final class TourTarget implements Target {
        private final TourServiceGrpc.TourServiceBlockingStub stub;

        TourTarget(ChannelRegistry channels) {
            this.stub = TourServiceGrpc.newBlockingStub(channels.lookup("acme.tours.v1.TourService"));
        }

        @Override
        public void forward(Entry entry) {
            stub.listTours(ListToursRequest.newBuilder()
                    .setPage(PageRequest.newBuilder().setPageToken(entry.paymentPromiseId()))
                    .build());
        }
    }

    /** Hands entries to acme.ledger.v1.PostingBatchAdminService. */
    static final class PostingBatchAdminTarget implements Target {
        private final PostingBatchAdminServiceGrpc.PostingBatchAdminServiceBlockingStub stub;

        PostingBatchAdminTarget(ChannelRegistry channels) {
            this.stub = PostingBatchAdminServiceGrpc.newBlockingStub(channels.lookup("acme.ledger.v1.PostingBatchAdminService"));
        }

        @Override
        public void forward(Entry entry) {
            stub.inspectPostingBatch(InspectPostingBatchRequest.newBuilder()
                    .setPostingBatchId(entry.referenceId())
                    .build());
        }
    }

    /** Passes entries to acme.customers.v1.CustomerApprovalService. */
    static final class CustomerApprovalTarget implements Target {
        private final CustomerApprovalServiceGrpc.CustomerApprovalServiceBlockingStub stub;

        CustomerApprovalTarget(ChannelRegistry channels) {
            this.stub = CustomerApprovalServiceGrpc.newBlockingStub(channels.lookup("acme.customers.v1.CustomerApprovalService"));
        }

        @Override
        public void forward(Entry entry) {
            stub.rejectCustomer(RejectCustomerRequest.newBuilder()
                    .setCustomer(Customer.newBuilder().setCustomerId(entry.title()))
                    .build());
        }
    }

    /** Sends entries to acme.banking.v1.StandingOrderValidationService. */
    static final class StandingOrderValidationTarget implements Target {
        private final StandingOrderValidationServiceGrpc.StandingOrderValidationServiceBlockingStub stub;

        StandingOrderValidationTarget(ChannelRegistry channels) {
            this.stub = StandingOrderValidationServiceGrpc.newBlockingStub(channels.lookup("acme.banking.v1.StandingOrderValidationService"));
        }

        @Override
        public void forward(Entry entry) {
            stub.scoreStandingOrder(ScoreStandingOrderRequest.newBuilder()
                    .setReason(entry.referenceId())
                    .setStandingOrderId(entry.title())
                    .setStandingOrder(StandingOrder.newBuilder().setStandingOrderId(entry.paymentPromiseId()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var source = PaymentPromiseApprovalServiceGrpc.newBlockingStub(channels.lookup("acme.collections.v1.PaymentPromiseApprovalService"));
        var found = source.commentPaymentPromiseApproval(CommentPaymentPromiseApprovalRequest.newBuilder().setPaymentPromiseId("live-relay-payment-promise-approval-id").build());
        Entry entry = new Entry(
                Text.normalize(found.getPaymentPromise().getPaymentPromiseId()),
                found.getResult().getMessage(),
                found.getPaymentPromise().getTitle(),
                found.getOutcome().getReferenceId());
        routeRelayPaymentPromiseApprovalId("standing-order-validation", entry, Map.of(
                "tour", new TourTarget(channels),
                "posting-batch-admin", new PostingBatchAdminTarget(channels),
                "customer-approval", new CustomerApprovalTarget(channels),
                "standing-order-validation", new StandingOrderValidationTarget(channels)));
    }

    /** Hands an entry to the target registered for its kind. */
    static void routeRelayPaymentPromiseApprovalId(String kind, Entry entry, Map<String, Target> registry) {
        Target target = registry.get(kind);
        if (target == null) {
            throw new IllegalStateException("nothing registered for " + kind);
        }
        target.forward(entry);
    }
}
