package com.acme.finance.ops.closeopssync;

import com.acme.audit.v1.AuditTrailAdminServiceGrpc;
import com.acme.audit.v1.InspectAuditTrailRequest;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.insurance.v1.GetPolicyRatesRequest;
import com.acme.insurance.v1.PolicyCalculationServiceGrpc;
import com.acme.invoicing.v1.EInvoice;
import com.acme.invoicing.v1.EInvoiceCalculationServiceGrpc;
import com.acme.invoicing.v1.SimulateEInvoiceRequest;
import com.acme.messaging.v1.CloneConversationRequest;
import com.acme.messaging.v1.ConversationServiceGrpc;
import java.util.List;

/** Reads acme.messaging.v1.ConversationService/CloneConversation and hands what it keeps to the sink of its kind. */
final class HandOffConversationSubject {
    private HandOffConversationSubject() {}

    /** What the job keeps of each CloneConversation response. */
    record Row(String subject, String conversationId) {}

    /** Where the job hands each item. */
    interface Sink {
        void write(Row item);
    }

    /** Writes items to acme.invoicing.v1.EInvoiceCalculationService. */
    static final class EInvoiceCalculationSink implements Sink {
        private final EInvoiceCalculationServiceGrpc.EInvoiceCalculationServiceBlockingStub stub;

        EInvoiceCalculationSink(ChannelRegistry channels) {
            this.stub = EInvoiceCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.invoicing.v1.EInvoiceCalculationService"));
        }

        @Override
        public void write(Row item) {
            stub.simulateEInvoice(SimulateEInvoiceRequest.newBuilder()
                    .setEInvoice(EInvoice.newBuilder().setNumber(item.subject()))
                    .setEInvoiceId(item.conversationId())
                    .build());
        }
    }

    /** Writes items to acme.insurance.v1.PolicyCalculationService. */
    static final class PolicyCalculationSink implements Sink {
        private final PolicyCalculationServiceGrpc.PolicyCalculationServiceBlockingStub stub;

        PolicyCalculationSink(ChannelRegistry channels) {
            this.stub = PolicyCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.insurance.v1.PolicyCalculationService"));
        }

        @Override
        public void write(Row item) {
            stub.getPolicyRates(GetPolicyRatesRequest.newBuilder().setPolicyId(item.subject()).build());
        }
    }

    /** Passes items to acme.audit.v1.AuditTrailAdminService. */
    static final class AuditTrailAdminSink implements Sink {
        private final AuditTrailAdminServiceGrpc.AuditTrailAdminServiceBlockingStub stub;

        AuditTrailAdminSink(ChannelRegistry channels) {
            this.stub = AuditTrailAdminServiceGrpc.newBlockingStub(channels.lookup("acme.audit.v1.AuditTrailAdminService"));
        }

        @Override
        public void write(Row item) {
            stub.inspectAuditTrail(InspectAuditTrailRequest.newBuilder()
                    .setAuditTrailId(item.conversationId())
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var origin = ConversationServiceGrpc.newBlockingStub(channels.lookup("acme.messaging.v1.ConversationService"));
        var found = origin.cloneConversation(CloneConversationRequest.newBuilder().setRequestId("default-hand-off-conversation-subject").build());
        Row item = new Row(found.getConversation().getSubject(), found.getConversation().getConversationId());
        for (Sink sink : List.of(
                new EInvoiceCalculationSink(channels),
                new PolicyCalculationSink(channels),
                new AuditTrailAdminSink(channels))) {
            sink.write(item);
        }
    }
}
