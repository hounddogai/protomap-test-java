package com.acme.finance.ops.creditreconciler;

import com.acme.customers.v1.CustomerLifecycleServiceGrpc;
import com.acme.customers.v1.ExpireCustomerRequest;
import com.acme.edgegateway.v1.BatchGetRouteBindingsRequest;
import com.acme.edgegateway.v1.RouteBindingServiceGrpc;
import com.acme.expenses.v1.Receipt;
import com.acme.expenses.v1.ReceiptLifecycleServiceGrpc;
import com.acme.expenses.v1.ScheduleReceiptExpiryRequest;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.fleet.v1.GetVehicleRequest;
import com.acme.fleet.v1.VehicleServiceGrpc;
import java.util.List;

/** Reads acme.edgegateway.v1.RouteBindingService/BatchGetRouteBindings and hands what it keeps to the writer of its kind. */
final class MirrorGetRouteBindingsId {
    private MirrorGetRouteBindingsId() {}

    /** What the job keeps of each BatchGetRouteBindings response. */
    record Fields(String correlationId, String nextPageToken, String status) {}

    /** Where the job hands each entry. */
    interface Writer {
        void push(Fields entry);
    }

    /** Sends entries to acme.customers.v1.CustomerLifecycleService. */
    static final class CustomerLifecycleWriter implements Writer {
        private final CustomerLifecycleServiceGrpc.CustomerLifecycleServiceBlockingStub stub;

        CustomerLifecycleWriter(ChannelRegistry channels) {
            this.stub = CustomerLifecycleServiceGrpc.newBlockingStub(channels.lookup("acme.customers.v1.CustomerLifecycleService"));
        }

        @Override
        public void push(Fields entry) {
            stub.expireCustomer(ExpireCustomerRequest.newBuilder()
                    .setDetails(ExpireCustomerRequest.Details.newBuilder().setReasonCode(entry.nextPageToken()))
                    .build());
        }
    }

    /** Passes entries to acme.fleet.v1.VehicleService. */
    static final class VehicleWriter implements Writer {
        private final VehicleServiceGrpc.VehicleServiceBlockingStub stub;

        VehicleWriter(ChannelRegistry channels) {
            this.stub = VehicleServiceGrpc.newBlockingStub(channels.lookup("acme.fleet.v1.VehicleService"));
        }

        @Override
        public void push(Fields entry) {
            stub.getVehicle(GetVehicleRequest.newBuilder().setVehicleId(entry.nextPageToken()).build());
        }
    }

    /** Sends entries to acme.expenses.v1.ReceiptLifecycleService. */
    static final class ReceiptLifecycleWriter implements Writer {
        private final ReceiptLifecycleServiceGrpc.ReceiptLifecycleServiceBlockingStub stub;

        ReceiptLifecycleWriter(ChannelRegistry channels) {
            this.stub = ReceiptLifecycleServiceGrpc.newBlockingStub(channels.lookup("acme.expenses.v1.ReceiptLifecycleService"));
        }

        @Override
        public void push(Fields entry) {
            stub.scheduleReceiptExpiry(ScheduleReceiptExpiryRequest.newBuilder()
                    .setReceipt(Receipt.newBuilder().setReceiptId(entry.correlationId()))
                    .setReceiptId(entry.status())
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var upstream = RouteBindingServiceGrpc.newBlockingStub(channels.lookup("acme.edgegateway.v1.RouteBindingService"));
        var got = upstream.batchGetRouteBindings(BatchGetRouteBindingsRequest.newBuilder().build());
        Fields entry = new Fields(
                Text.normalize(got.getResult().getCorrelationId()),
                Text.normalize(got.getPageInfo().getNextPageToken()),
                got.getResult().getStatus());
        List<Writer> chain = List.of(
                new CustomerLifecycleWriter(channels),
                new VehicleWriter(channels),
                new ReceiptLifecycleWriter(channels));
        chain.get(2).push(entry);
    }
}
