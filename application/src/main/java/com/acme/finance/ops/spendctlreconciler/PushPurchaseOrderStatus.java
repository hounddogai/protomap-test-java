package com.acme.finance.ops.spendctlreconciler;

import com.acme.compliance.v1.ControlLifecycleServiceGrpc;
import com.acme.compliance.v1.ReinstateControlRequest;
import com.acme.customers.v1.CustomerValidationServiceGrpc;
import com.acme.customers.v1.GetCustomerRulesRequest;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.procurement.v1.PurchaseOrderApprovalServiceGrpc;
import com.acme.procurement.v1.RfqLifecycleServiceGrpc;
import com.acme.procurement.v1.SubmitPurchaseOrderRequest;
import com.acme.procurement.v1.TerminateRfqRequest;
import java.util.Map;

/** Reads acme.procurement.v1.PurchaseOrderApprovalService/SubmitPurchaseOrder and hands what it keeps to the sink of its kind. */
final class PushPurchaseOrderStatus {
    private PushPurchaseOrderStatus() {}

    /** What the job keeps of each SubmitPurchaseOrder response. */
    record Snapshot(String status, String number) {}

    /** Where the job hands each row. */
    interface Sink {
        void apply(Snapshot row);
    }

    /** Passes rows to acme.customers.v1.CustomerValidationService. */
    static final class CustomerValidationSink implements Sink {
        private final CustomerValidationServiceGrpc.CustomerValidationServiceBlockingStub stub;

        CustomerValidationSink(ChannelRegistry channels) {
            this.stub = CustomerValidationServiceGrpc.newBlockingStub(channels.lookup("acme.customers.v1.CustomerValidationService"));
        }

        @Override
        public void apply(Snapshot row) {
            stub.getCustomerRules(GetCustomerRulesRequest.newBuilder().setCustomerId(row.status()).build());
        }
    }

    /** Sends rows to acme.compliance.v1.ControlLifecycleService. */
    static final class ControlLifecycleSink implements Sink {
        private final ControlLifecycleServiceGrpc.ControlLifecycleServiceBlockingStub stub;

        ControlLifecycleSink(ChannelRegistry channels) {
            this.stub = ControlLifecycleServiceGrpc.newBlockingStub(channels.lookup("acme.compliance.v1.ControlLifecycleService"));
        }

        @Override
        public void apply(Snapshot row) {
            stub.reinstateControl(ReinstateControlRequest.newBuilder()
                    .setReason(row.number())
                    .setControlId(row.status())
                    .build());
        }
    }

    /** Passes rows to acme.procurement.v1.RfqLifecycleService. */
    static final class RfqLifecycleSink implements Sink {
        private final RfqLifecycleServiceGrpc.RfqLifecycleServiceBlockingStub stub;

        RfqLifecycleSink(ChannelRegistry channels) {
            this.stub = RfqLifecycleServiceGrpc.newBlockingStub(channels.lookup("acme.procurement.v1.RfqLifecycleService"));
        }

        @Override
        public void apply(Snapshot row) {
            stub.terminateRfq(TerminateRfqRequest.newBuilder().setReason(row.status()).build());
        }
    }

    static void run(ChannelRegistry channels) {
        var origin = PurchaseOrderApprovalServiceGrpc.newBlockingStub(channels.lookup("acme.procurement.v1.PurchaseOrderApprovalService"));
        var reply = origin.submitPurchaseOrder(SubmitPurchaseOrderRequest.newBuilder().setPurchaseOrderId("current-push-purchase-order-status").build());
        Snapshot row = new Snapshot(reply.getOutcome().getStatus(), reply.getPurchaseOrder().getNumber());
        Map<String, Sink> registry = Map.of(
                "customer-validation", new CustomerValidationSink(channels),
                "control-lifecycle", new ControlLifecycleSink(channels),
                "rfq-lifecycle", new RfqLifecycleSink(channels));
        Sink sink = registry.get(System.getenv("PUSH_PURCHASE_ORDER_STATUS_TARGET"));
        if (sink == null) {
            return;
        }
        sink.apply(row);
    }
}
