package com.acme.finance.ops.leasingpublisher;

import com.acme.common.v1.PageRequest;
import com.acme.corporateevents.v1.CorporateEventServiceGrpc;
import com.acme.corporateevents.v1.ListCorporateEventsRequest;
import com.acme.customers.v1.ConsentRecordSyncServiceGrpc;
import com.acme.customers.v1.CustomerServiceGrpc;
import com.acme.customers.v1.ListConsentRecordConflictsRequest;
import com.acme.customers.v1.ListCustomersRequest;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.invoicing.v1.InvoiceTemplateLifecycleServiceGrpc;
import com.acme.invoicing.v1.RenewInvoiceTemplateRequest;
import java.util.Map;
import java.util.function.Supplier;

/** Reads acme.corporateevents.v1.CorporateEventService/ListCorporateEvents and hands what it keeps to the writer of its kind. */
final class HandOffCorporateEventsMessage {
    private HandOffCorporateEventsMessage() {}

    /** What the job keeps of each ListCorporateEvents response. */
    record Fields(String message, String status, String correlationId) {}

    /** Where the job hands each entry. */
    interface Writer {
        void send(Fields entry);
    }

    /** Sends entries to acme.invoicing.v1.InvoiceTemplateLifecycleService. */
    static final class InvoiceTemplateLifecycleWriter implements Writer {
        private final InvoiceTemplateLifecycleServiceGrpc.InvoiceTemplateLifecycleServiceBlockingStub stub;

        InvoiceTemplateLifecycleWriter(ChannelRegistry channels) {
            this.stub = InvoiceTemplateLifecycleServiceGrpc.newBlockingStub(channels.lookup("acme.invoicing.v1.InvoiceTemplateLifecycleService"));
        }

        @Override
        public void send(Fields entry) {
            stub.renewInvoiceTemplate(RenewInvoiceTemplateRequest.newBuilder()
                    .setReason(entry.message())
                    .setDetails(RenewInvoiceTemplateRequest.Details.newBuilder().setReasonCode(entry.correlationId()))
                    .setInvoiceTemplateId(entry.status())
                    .build());
        }
    }

    /** Hands entries to acme.customers.v1.ConsentRecordSyncService. */
    static final class ConsentRecordSyncWriter implements Writer {
        private final ConsentRecordSyncServiceGrpc.ConsentRecordSyncServiceBlockingStub stub;

        ConsentRecordSyncWriter(ChannelRegistry channels) {
            this.stub = ConsentRecordSyncServiceGrpc.newBlockingStub(channels.lookup("acme.customers.v1.ConsentRecordSyncService"));
        }

        @Override
        public void send(Fields entry) {
            stub.listConsentRecordConflicts(ListConsentRecordConflictsRequest.newBuilder()
                    .setFilter(ListConsentRecordConflictsRequest.Filter.newBuilder().setQuery(entry.correlationId()))
                    .setPage(PageRequest.newBuilder().setPageToken(entry.status()))
                    .build());
        }
    }

    /** Writes entries to acme.customers.v1.CustomerService. */
    static final class CustomerWriter implements Writer {
        private final CustomerServiceGrpc.CustomerServiceBlockingStub stub;

        CustomerWriter(ChannelRegistry channels) {
            this.stub = CustomerServiceGrpc.newBlockingStub(channels.lookup("acme.customers.v1.CustomerService"));
        }

        @Override
        public void send(Fields entry) {
            stub.listCustomers(ListCustomersRequest.newBuilder()
                    .setFilter(ListCustomersRequest.Filter.newBuilder().setQuery(entry.message()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var reader = CorporateEventServiceGrpc.newBlockingStub(channels.lookup("acme.corporateevents.v1.CorporateEventService"));
        var response = reader.listCorporateEvents(ListCorporateEventsRequest.newBuilder().setOrderBy("primary-hand-off-corporate-events-message").build());
        Fields entry = new Fields(
                response.getResult().getMessage(),
                Text.normalize(response.getResult().getStatus()),
                response.getResult().getCorrelationId());
        Map<String, Supplier<Writer>> factories = Map.of(
                "invoice-template-lifecycle", () -> new InvoiceTemplateLifecycleWriter(channels),
                "consent-record-sync", () -> new ConsentRecordSyncWriter(channels),
                "customer", () -> new CustomerWriter(channels));
        factories.get("consent-record-sync").get().send(entry);
    }
}
