package com.acme.finance.ops.fpnareplicator;

import com.acme.billing.v1.PaymentTermLifecycleServiceGrpc;
import com.acme.billing.v1.SchedulePaymentTermExpiryRequest;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.financeportal.v1.FinanceWorkspaceServiceGrpc;
import com.acme.financeportal.v1.GetFinanceWorkspaceRequest;
import com.acme.insurance.v1.ClaimLifecycleServiceGrpc;
import com.acme.insurance.v1.ScheduleClaimExpiryRequest;
import com.acme.invoicing.v1.CreateInvoiceBatchRequest;
import com.acme.invoicing.v1.InvoiceBatchServiceGrpc;
import com.acme.payroll.v1.ScheduleTaxWithholdingReportRequest;
import com.acme.payroll.v1.TaxWithholdingReportingServiceGrpc;
import java.util.Map;

/** Reads acme.payroll.v1.TaxWithholdingReportingService/ScheduleTaxWithholdingReport and hands what it keeps to the handoff of its kind. */
final class ExportTaxWithholdingReportTimezone {
    private ExportTaxWithholdingReportTimezone() {}

    /** What the job keeps of each ScheduleTaxWithholdingReport response. */
    record Fields(String timezone, String correlationId) {}

    /** Where the job hands each snapshot. */
    interface Handoff {
        void deliver(Fields snapshot);
    }

    /** Passes snapshots to acme.invoicing.v1.InvoiceBatchService. */
    static final class InvoiceBatchHandoff implements Handoff {
        private final InvoiceBatchServiceGrpc.InvoiceBatchServiceBlockingStub stub;

        InvoiceBatchHandoff(ChannelRegistry channels) {
            this.stub = InvoiceBatchServiceGrpc.newBlockingStub(channels.lookup("acme.invoicing.v1.InvoiceBatchService"));
        }

        @Override
        public void deliver(Fields snapshot) {
            stub.createInvoiceBatch(CreateInvoiceBatchRequest.newBuilder().setRequestId(snapshot.timezone()).build());
        }
    }

    /** Passes snapshots to acme.financeportal.v1.FinanceWorkspaceService. */
    static final class FinanceWorkspaceHandoff implements Handoff {
        private final FinanceWorkspaceServiceGrpc.FinanceWorkspaceServiceBlockingStub stub;

        FinanceWorkspaceHandoff(ChannelRegistry channels) {
            this.stub = FinanceWorkspaceServiceGrpc.newBlockingStub(channels.lookup("acme.financeportal.v1.FinanceWorkspaceService"));
        }

        @Override
        public void deliver(Fields snapshot) {
            stub.getFinanceWorkspace(GetFinanceWorkspaceRequest.newBuilder()
                    .setFinanceWorkspaceId(snapshot.timezone())
                    .build());
        }
    }

    /** Writes snapshots to acme.insurance.v1.ClaimLifecycleService. */
    static final class ClaimLifecycleHandoff implements Handoff {
        private final ClaimLifecycleServiceGrpc.ClaimLifecycleServiceBlockingStub stub;

        ClaimLifecycleHandoff(ChannelRegistry channels) {
            this.stub = ClaimLifecycleServiceGrpc.newBlockingStub(channels.lookup("acme.insurance.v1.ClaimLifecycleService"));
        }

        @Override
        public void deliver(Fields snapshot) {
            stub.scheduleClaimExpiry(ScheduleClaimExpiryRequest.newBuilder()
                    .setClaimId(snapshot.correlationId())
                    .setDetails(ScheduleClaimExpiryRequest.Details.newBuilder().setStep(snapshot.timezone()))
                    .build());
        }
    }

    /** Writes snapshots to acme.billing.v1.PaymentTermLifecycleService. */
    static final class PaymentTermLifecycleHandoff implements Handoff {
        private final PaymentTermLifecycleServiceGrpc.PaymentTermLifecycleServiceBlockingStub stub;

        PaymentTermLifecycleHandoff(ChannelRegistry channels) {
            this.stub = PaymentTermLifecycleServiceGrpc.newBlockingStub(channels.lookup("acme.billing.v1.PaymentTermLifecycleService"));
        }

        @Override
        public void deliver(Fields snapshot) {
            stub.schedulePaymentTermExpiry(SchedulePaymentTermExpiryRequest.newBuilder()
                    .setDetails(SchedulePaymentTermExpiryRequest.Details.newBuilder().setStep(snapshot.timezone()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var origin = TaxWithholdingReportingServiceGrpc.newBlockingStub(channels.lookup("acme.payroll.v1.TaxWithholdingReportingService"));
        var reply = origin.scheduleTaxWithholdingReport(ScheduleTaxWithholdingReportRequest.newBuilder().setReason("live-export-tax-withholding-report-timezone").build());
        Fields snapshot = new Fields(
                reply.getPeriod().getTimezone(),
                Text.normalize(reply.getResult().getCorrelationId()));
        Map<String, Handoff> registry = Map.of(
                "invoice-batch", new InvoiceBatchHandoff(channels),
                "finance-workspace", new FinanceWorkspaceHandoff(channels),
                "claim-lifecycle", new ClaimLifecycleHandoff(channels),
                "payment-term-lifecycle", new PaymentTermLifecycleHandoff(channels));
        registry.get("payment-term-lifecycle").deliver(snapshot);
    }
}
