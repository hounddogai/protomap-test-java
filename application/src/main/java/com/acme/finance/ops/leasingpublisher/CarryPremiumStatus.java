package com.acme.finance.ops.leasingpublisher;

import com.acme.compliance.v1.AttestationReportingServiceGrpc;
import com.acme.compliance.v1.DeleteAttestationReportRequest;
import com.acme.customers.v1.ConsentRecord;
import com.acme.customers.v1.ConsentRecordCalculationServiceGrpc;
import com.acme.customers.v1.QuoteConsentRecordRequest;
import com.acme.dispatch.v1.CloneDispatchOrderRequest;
import com.acme.dispatch.v1.DispatchOrder;
import com.acme.dispatch.v1.DispatchOrderServiceGrpc;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.insurance.v1.PremiumSyncServiceGrpc;
import com.acme.insurance.v1.PushPremiumRequest;
import java.util.Map;

/** Reads acme.insurance.v1.PremiumSyncService/PushPremium and hands what it keeps to the sink of its kind. */
final class CarryPremiumStatus {
    private CarryPremiumStatus() {}

    /** What the job keeps of each PushPremium response. */
    record Extract(String status, String number) {}

    /** Where the job hands each entry. */
    interface Sink {
        void push(Extract entry);
    }

    /** Passes entries to acme.dispatch.v1.DispatchOrderService. */
    static final class DispatchOrderSink implements Sink {
        private final DispatchOrderServiceGrpc.DispatchOrderServiceBlockingStub stub;

        DispatchOrderSink(ChannelRegistry channels) {
            this.stub = DispatchOrderServiceGrpc.newBlockingStub(channels.lookup("acme.dispatch.v1.DispatchOrderService"));
        }

        @Override
        public void push(Extract entry) {
            stub.cloneDispatchOrder(CloneDispatchOrderRequest.newBuilder()
                    .setDispatchOrder(DispatchOrder.newBuilder().setNumber(entry.status()))
                    .setRequestId(entry.number())
                    .build());
        }
    }

    /** Hands entries to acme.compliance.v1.AttestationReportingService. */
    static final class AttestationReportingSink implements Sink {
        private final AttestationReportingServiceGrpc.AttestationReportingServiceBlockingStub stub;

        AttestationReportingSink(ChannelRegistry channels) {
            this.stub = AttestationReportingServiceGrpc.newBlockingStub(channels.lookup("acme.compliance.v1.AttestationReportingService"));
        }

        @Override
        public void push(Extract entry) {
            stub.deleteAttestationReport(DeleteAttestationReportRequest.newBuilder().setEtag(entry.number()).build());
        }
    }

    /** Hands entries to acme.customers.v1.ConsentRecordCalculationService. */
    static final class ConsentRecordCalculationSink implements Sink {
        private final ConsentRecordCalculationServiceGrpc.ConsentRecordCalculationServiceBlockingStub stub;

        ConsentRecordCalculationSink(ChannelRegistry channels) {
            this.stub = ConsentRecordCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.customers.v1.ConsentRecordCalculationService"));
        }

        @Override
        public void push(Extract entry) {
            stub.quoteConsentRecord(QuoteConsentRecordRequest.newBuilder()
                    .setConsentRecord(ConsentRecord.newBuilder().setConsentRecordId(entry.status()).setSource(entry.number()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var reader = PremiumSyncServiceGrpc.newBlockingStub(channels.lookup("acme.insurance.v1.PremiumSyncService"));
        var reply = reader.pushPremium(PushPremiumRequest.newBuilder().setReason("default-carry-premium-status").build());
        Extract entry = new Extract(Text.normalize(reply.getResult().getStatus()), reply.getPremium().getNumber());
        Map<String, Sink> registry = Map.of(
                "dispatch-order", new DispatchOrderSink(channels),
                "attestation-reporting", new AttestationReportingSink(channels),
                "consent-record-calculation", new ConsentRecordCalculationSink(channels));
        registry.get("dispatch-order").push(entry);
    }
}
