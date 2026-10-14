package com.acme.finance.ops.leasingpublisher;

import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.invoicing.v1.InvoiceTemplate;
import com.acme.invoicing.v1.InvoiceTemplateValidationServiceGrpc;
import com.acme.invoicing.v1.PreviewInvoiceTemplateRequest;
import com.acme.licensing.v1.FindSoftwareLicensesRequest;
import com.acme.licensing.v1.SoftwareLicenseQueryServiceGrpc;
import com.acme.treasury.v1.CashPositionCalculationServiceGrpc;
import com.acme.treasury.v1.CompareCashPositionOptionsRequest;
import java.util.Map;

/** Reads acme.treasury.v1.CashPositionCalculationService/CompareCashPositionOptions and hands what it keeps to the destination of its kind. */
final class ForwardCashPositionOptionsMessage {
    private ForwardCashPositionOptionsMessage() {}

    /** What the job keeps of each CompareCashPositionOptions response. */
    record Extract(String message, String currencyCode) {}

    /** Where the job hands each item. */
    interface Destination {
        void push(Extract item);
    }

    /** Passes items to acme.invoicing.v1.InvoiceTemplateValidationService. */
    static final class InvoiceTemplateValidationDestination implements Destination {
        private final InvoiceTemplateValidationServiceGrpc.InvoiceTemplateValidationServiceBlockingStub stub;

        InvoiceTemplateValidationDestination(ChannelRegistry channels) {
            this.stub = InvoiceTemplateValidationServiceGrpc.newBlockingStub(channels.lookup("acme.invoicing.v1.InvoiceTemplateValidationService"));
        }

        @Override
        public void push(Extract item) {
            stub.previewInvoiceTemplate(PreviewInvoiceTemplateRequest.newBuilder()
                    .setInvoiceTemplate(InvoiceTemplate.newBuilder().setInvoiceTemplateId(item.currencyCode()))
                    .setInvoiceTemplateId(item.message())
                    .build());
        }
    }

    /** Hands items to acme.licensing.v1.SoftwareLicenseQueryService. */
    static final class SoftwareLicenseQueryDestination implements Destination {
        private final SoftwareLicenseQueryServiceGrpc.SoftwareLicenseQueryServiceBlockingStub stub;

        SoftwareLicenseQueryDestination(ChannelRegistry channels) {
            this.stub = SoftwareLicenseQueryServiceGrpc.newBlockingStub(channels.lookup("acme.licensing.v1.SoftwareLicenseQueryService"));
        }

        @Override
        public void push(Extract item) {
            stub.findSoftwareLicenses(FindSoftwareLicensesRequest.newBuilder()
                    .setFilter(FindSoftwareLicensesRequest.Filter.newBuilder().setQuery(item.currencyCode()).setRegion(item.message()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var origin = CashPositionCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.treasury.v1.CashPositionCalculationService"));
        var found = origin.compareCashPositionOptions(CompareCashPositionOptionsRequest.newBuilder().setReason("main-forward-cash-position-options-message").build());
        Extract item = new Extract(
                Text.normalize(found.getResult().getMessage()),
                found.getCashPosition().getCurrencyCode());
        Map<String, Destination> registry = Map.of(
                "invoice-template-validation", new InvoiceTemplateValidationDestination(channels),
                "software-license-query", new SoftwareLicenseQueryDestination(channels));
        for (String kind : registry.keySet()) {
            if (!kind.equals("software-license-query")) {
                continue;
            }
            registry.get(kind).push(item);
        }
    }
}
