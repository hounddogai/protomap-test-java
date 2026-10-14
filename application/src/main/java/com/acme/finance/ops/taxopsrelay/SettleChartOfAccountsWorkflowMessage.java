package com.acme.finance.ops.taxopsrelay;

import com.acme.accounting.v1.ChartOfAccountsWorkflowServiceGrpc;
import com.acme.accounting.v1.InspectChartOfAccountsWorkflowRequest;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.invoicing.v1.InvoiceTemplate;
import com.acme.invoicing.v1.InvoiceTemplateValidationServiceGrpc;
import com.acme.invoicing.v1.ScoreInvoiceTemplateRequest;
import com.acme.suppliers.v1.DeleteSupplierRequest;
import com.acme.suppliers.v1.SupplierServiceGrpc;
import java.util.Map;
import java.util.function.Supplier;

/** Reads acme.accounting.v1.ChartOfAccountsWorkflowService/InspectChartOfAccountsWorkflow and hands what it keeps to the sink of its kind. */
final class SettleChartOfAccountsWorkflowMessage {
    private SettleChartOfAccountsWorkflowMessage() {}

    /** What the job keeps of each InspectChartOfAccountsWorkflow response. */
    record Fields(String message, String correlationId, String name, String status) {}

    /** Where the job hands each item. */
    interface Sink {
        void apply(Fields item);
    }

    /** Passes items to acme.invoicing.v1.InvoiceTemplateValidationService. */
    static final class InvoiceTemplateValidationSink implements Sink {
        private final InvoiceTemplateValidationServiceGrpc.InvoiceTemplateValidationServiceBlockingStub stub;

        InvoiceTemplateValidationSink(ChannelRegistry channels) {
            this.stub = InvoiceTemplateValidationServiceGrpc.newBlockingStub(channels.lookup("acme.invoicing.v1.InvoiceTemplateValidationService"));
        }

        @Override
        public void apply(Fields item) {
            stub.scoreInvoiceTemplate(ScoreInvoiceTemplateRequest.newBuilder()
                    .setInvoiceTemplate(InvoiceTemplate.newBuilder().setInvoiceTemplateId(item.message()))
                    .setInvoiceTemplateId(item.name())
                    .build());
        }
    }

    /** Writes items to acme.suppliers.v1.SupplierService. */
    static final class SupplierSink implements Sink {
        private final SupplierServiceGrpc.SupplierServiceBlockingStub stub;

        SupplierSink(ChannelRegistry channels) {
            this.stub = SupplierServiceGrpc.newBlockingStub(channels.lookup("acme.suppliers.v1.SupplierService"));
        }

        @Override
        public void apply(Fields item) {
            stub.deleteSupplier(DeleteSupplierRequest.newBuilder()
                    .setEtag(item.message())
                    .setReason(item.status())
                    .setSupplierId(item.correlationId())
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var upstream = ChartOfAccountsWorkflowServiceGrpc.newBlockingStub(channels.lookup("acme.accounting.v1.ChartOfAccountsWorkflowService"));
        var got = upstream.inspectChartOfAccountsWorkflow(InspectChartOfAccountsWorkflowRequest.newBuilder().setChartOfAccountsId("main-settle-chart-of-accounts-workflow-message").build());
        Fields item = new Fields(
                got.getResult().getMessage(),
                got.getResult().getCorrelationId(),
                Text.normalize(got.getChartOfAccounts().getName()),
                Text.normalize(got.getResult().getStatus()));
        Map<String, Supplier<Sink>> factories = Map.of(
                "invoice-template-validation", () -> new InvoiceTemplateValidationSink(channels),
                "supplier", () -> new SupplierSink(channels));
        factories.get("invoice-template-validation").get().apply(item);
    }
}
