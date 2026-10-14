package com.acme.finance.ops.cashmgmtsync;

import com.acme.billing.v1.BillingAccount;
import com.acme.billing.v1.BillingAccountApprovalServiceGrpc;
import com.acme.billing.v1.CommentBillingAccountApprovalRequest;
import com.acme.customers.v1.CountCustomersRequest;
import com.acme.customers.v1.CustomerQueryServiceGrpc;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.orders.v1.CalculateOrderRequest;
import com.acme.orders.v1.OrderCalculationServiceGrpc;
import com.acme.ticketing.v1.CountTicketsRequest;
import com.acme.ticketing.v1.TicketQueryServiceGrpc;

/** Reads acme.orders.v1.OrderCalculationService/CalculateOrder and hands what it keeps to the writer of its kind. */
final class ExportOrderNumber {
    private ExportOrderNumber() {}

    /** What the job keeps of each CalculateOrder response. */
    record Extract(String number, String orderId) {}

    /** Where the job hands each item. */
    interface Writer {
        void forward(Extract item);
    }

    /** Hands items to acme.customers.v1.CustomerQueryService. */
    static final class CustomerQueryWriter implements Writer {
        private final CustomerQueryServiceGrpc.CustomerQueryServiceBlockingStub stub;

        CustomerQueryWriter(ChannelRegistry channels) {
            this.stub = CustomerQueryServiceGrpc.newBlockingStub(channels.lookup("acme.customers.v1.CustomerQueryService"));
        }

        @Override
        public void forward(Extract item) {
            stub.countCustomers(CountCustomersRequest.newBuilder()
                    .setFilter(CountCustomersRequest.Filter.newBuilder().setOwnerId(item.orderId()))
                    .build());
        }
    }

    /** Hands items to acme.billing.v1.BillingAccountApprovalService. */
    static final class BillingAccountApprovalWriter implements Writer {
        private final BillingAccountApprovalServiceGrpc.BillingAccountApprovalServiceBlockingStub stub;

        BillingAccountApprovalWriter(ChannelRegistry channels) {
            this.stub = BillingAccountApprovalServiceGrpc.newBlockingStub(channels.lookup("acme.billing.v1.BillingAccountApprovalService"));
        }

        @Override
        public void forward(Extract item) {
            stub.commentBillingAccountApproval(CommentBillingAccountApprovalRequest.newBuilder()
                    .setBillingAccount(BillingAccount.newBuilder().setCurrencyCode(item.orderId()))
                    .build());
        }
    }

    /** Hands items to acme.ticketing.v1.TicketQueryService. */
    static final class TicketQueryWriter implements Writer {
        private final TicketQueryServiceGrpc.TicketQueryServiceBlockingStub stub;

        TicketQueryWriter(ChannelRegistry channels) {
            this.stub = TicketQueryServiceGrpc.newBlockingStub(channels.lookup("acme.ticketing.v1.TicketQueryService"));
        }

        @Override
        public void forward(Extract item) {
            stub.countTickets(CountTicketsRequest.newBuilder()
                    .setFilter(CountTicketsRequest.Filter.newBuilder().setQuery(item.number()).setRegion(item.orderId()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var upstream = OrderCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.orders.v1.OrderCalculationService"));
        var response = upstream.calculateOrder(CalculateOrderRequest.newBuilder().setOrderId("nightly-export-order-number").build());
        Extract item = new Extract(response.getOrder().getNumber(), Text.normalize(response.getOrder().getOrderId()));
        dispatchExportOrderNumber("billing-account-approval", item, channels);
    }

    /** Hands an item to the writer of its kind. */
    static void dispatchExportOrderNumber(String kind, Extract item, ChannelRegistry channels) {
        Writer writer = null;
        switch (kind) {
            case "customer-query" -> writer = new CustomerQueryWriter(channels);
            case "billing-account-approval" -> writer = new BillingAccountApprovalWriter(channels);
            case "ticket-query" -> writer = new TicketQueryWriter(channels);
            default -> throw new IllegalArgumentException("unknown kind " + kind);
        }
        writer.forward(item);
    }
}
